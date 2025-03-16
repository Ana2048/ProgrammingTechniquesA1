package presentation.model;

import business.Employee;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class EmployeeTableModel extends AbstractTableModel {

    private final String[] columnNames = {"ID", "Name", "Total Tasks", "Completed Tasks"};
    private List<Employee> employees;

    public EmployeeTableModel(List<Employee> employees) {
        this.employees = employees;
    }

    @Override
    public int getRowCount() {
        return employees.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Employee emp = employees.get(rowIndex);
        switch (columnIndex) {
            case 0: return emp.getId();
            case 1: return emp.getName();
            case 2: return emp.getTasks().size();
            case 3: return emp.getTasks().stream().filter(t -> t.getStatus().equals("Completed")).count();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    public Employee getEmployeeAt(int rowIndex) {
        return employees.get(rowIndex);
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
        fireTableRowsInserted(employees.size() - 1, employees.size() - 1);
    }

    public void removeEmployee(int rowIndex) {
        employees.remove(rowIndex);
        fireTableRowsDeleted(rowIndex, rowIndex);
    }

    public void refresh() {
        fireTableDataChanged();
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public void addRow(Object[] objects) {
        fireTableRowsInserted(employees.size() - 1, employees.size() - 1);
    }

    public void removeRow(int row) {
        fireTableRowsDeleted(row, row);
    }
}
