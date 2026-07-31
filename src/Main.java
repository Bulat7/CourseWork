import java.util.Objects;

public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook("Employees");

        Employee devid = new Employee("DavidSmith", 2, 50);
        Employee amanda = new Employee("AmandaJohns", 4, 400);
        Employee ivan = new Employee("IvanSmirnov", 3, 450);
        Employee sandra = new Employee("SandraBullock", 4,420);
        Employee anna = new Employee("AnnaRomanov", 4, 380);

        System.out.println(Employee.getCount());
        ivan.setSalary(0);
        System.out.println(ivan.getSalary());
        System.out.println(amanda);
        devid.printShortInfo();

        book.addEmployee(devid);
        book.addEmployee(amanda);
        book.addEmployee(ivan);
        book.addEmployee(sandra);
        book.addEmployee(anna);

        book.printEmployees();

        double averge = book.averageSalary();
        System.out.println(averge);

        double devidProportionalTax = devid.proportionalTax();
        System.out.println(devidProportionalTax);

        double totalProportionalTaxes = book.totalProportionalTax();
        System.out.println(totalProportionalTaxes);

        double ivanProgressiveTax = ivan.progressiveTax();
        System.out.println(ivanProgressiveTax);

        double totalProgressiveTaxes = book.totalProgressiveTax();
        System.out.println(totalProgressiveTaxes);

        book.salaryIndexation(4);

        book.printEmployees();

        book.findFirstHightSalary(449);

        book.findFirstSmallestSalaryThenWage(390,2);

        System.out.println(book.employeeSalaryChek(400));

        System.out.println(book.employeeSalaryChek(404));

        book.addNewEmployee(new Employee("SergeyOstankovich",1,450));
        book.addNewEmployee(new Employee("IraKovalevski", 4, 450));
        book.addNewEmployee(new Employee("ErzhanErzhanov", 1,350));
        book.addNewEmployee(new Employee("EnrikeSantyago",3,400));
        book.addNewEmployee(new Employee("KarenAvanesyan",5, 430));
        book.addNewEmployee(new Employee("RozaSabyitova",2,330));
        book.addNewEmployee(new Employee("IgorZhirkov",2,410));

        book.printEmployees();




    }
}
class Employee {
    //Статестическая переменная счетчик
    private static int count = 0;

    //Поля нашего класса, естественно приватные, чтобы соблюсти принцип инкапсуляции
    private String fullName;
    private int department;
    private int salary;
    private int id;

    //Конструктор класса
    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        //Тут срабатывает наш счетчик каждый раз когда создается новый объект
        count++;
        //Тут мы записываем значение счетчика
        this.id = count;
    }
    //Геттеры
    public int getId() {
        return this.id;
    }
    public static int getCount() {
        return count;
    }
    public String getFullName() {
        return fullName;
    }
    public int getDepartment() {
        return department;
    }
    public int getSalary() {
        return salary;
    }
    // Сеттеры
    public void setDepartment(int department) {
        if (department >= 1 && department <= 5) {
            this.department = department;
        } else {
            System.out.println("Некорректное значение! Выберите один из 5 отделов.");
        }
    }
    public void setSalary(int salary) {
        if(salary >= 50 && salary <= 450) {
            this.salary = salary;
        } else {
            System.out.println("Некорректное значение!");
        }
    }

    @Override

    public boolean equals(Object object) {
        if (this==object) return true;
        if (object == null || this.getClass() != object.getClass()) return false;
        Employee other = (Employee) object;
        return Objects.equals(this.salary, other.salary);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(salary);
    }
    @Override
    public String toString() {
        return "ФИО - " + this.fullName + ", ИД - " + this.id + ", департамент - " + this.department + ", зарплата - " + this.salary + ".";
    }
    public void printShortInfo() {
        System.out.println("ФИО - " + this.fullName + ", зарплата - " + this.salary + ".");

    }
    public double proportionalTax() {
        return salary * 0.13;
    }

    public double progressiveTax() {
        int taxCase = 1;
        if(this.salary >= 150 && this.salary <350) {
            taxCase = 2;
        } else if (this.salary >= 350 ) {
            taxCase = 3;
        }
        switch (taxCase) {
            case 1:
                return  this.salary * 0.13;
            case 2:
                return this.salary * 0.17;
            case 3:
                return this.salary * 0.21;
            default:
                return 0.0;
        }
    }


}
//Класс с массивом внтури
class EmployeeBook {
    private String employeeName;
    private Employee[] employees = new Employee[10];
    private int count = 0;
    //Конструктор
    public EmployeeBook(String employeeName) {
        this.employeeName = employeeName;
    }
    //Метод кладет объект в ячейку массива
    public void addEmployee(Employee existingEmployee) {
        //защита от выхода за пределы массива
        if(count < employees.length) {
            //Поочередно укладываем в ячейки массива данные объектов
            employees[count] = existingEmployee;
            //Счетчик помогает нам переключать ячейки
            count++;
        } else {
            System.out.println("Места закончились!");
        }
    }
    public void printEmployees() {
        for(Employee emp : employees) {
            if(emp != null) {
                System.out.println(emp.toString());
            }
        }
    }

    public double averageSalary() {
        if (employees == null || count == 0) {
            return 0.0;
        }
        double total = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                total += emp.getSalary();

            }
        }
        return total / count;
    }

    public double totalProportionalTax() {
        double totalTaxes = 0;
        for(Employee emp : employees) {
            if(emp != null) {
                totalTaxes += emp.proportionalTax();
            }
        }
        return totalTaxes;
    }
    public double totalProgressiveTax() {
        double totalTaxes = 0;
        for(Employee emp : employees) {
            if(emp != null) {
                totalTaxes += emp.progressiveTax();
            }
        }
        return totalTaxes;
    }
    public void salaryIndexation(int department) {
        for(Employee emp : employees) {
            if(emp == null) {
                continue;
            }
            if(emp.getDepartment() != department) {
                continue;
            }
            double indexation = 0.01 * emp.getSalary();
            int newSalary = (int) (emp.getSalary() + indexation);
            emp.setSalary(newSalary);

        }
    }

    public void findFirstHightSalary(int target) {
        for(int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if(emp == null) {
                continue;
            }
            if(emp.getSalary() > target) {
                System.out.println("Номер сотрудника в списке - " + emp.getId());
                emp.printShortInfo();
                break;
            }
        }
    }
    public void findFirstSmallestSalaryThenWage(int wage, int employeeNumber) {
        int i = 0;
        while (i < employees.length) {
            Employee emp = employees[i];
            if(emp == null) {
                i++;
                continue;
            }
            if(emp.getId() < employeeNumber) {
                i++;
                continue;
            }
            if(emp.getSalary() < wage) {
                employeeNumber = emp.getId();
                System.out.println(employeeNumber);
                emp.printShortInfo();
                break;
            }
            i++;
        }

    }

    public boolean employeeSalaryChek(int targetSalary) {
        Employee someone = new Employee("", 0, targetSalary);
        for(Employee emp : employees) {
            if(emp == null) {
                continue;
            }
            if(emp.equals(someone)) {
                return true;
            }
        }
        return false;
    }

    public boolean addNewEmployee(Employee newEmployee) {
        if(count<employees.length) {
            employees[count] = newEmployee;
            count++;
            System.out.println("Добавлен новый работник - " + newEmployee.getFullName() + " порядковый номер " + newEmployee.getId());
            return true;

        } else {
            System.out.println("Закончились места!");
            return false;
        }
    }
}




