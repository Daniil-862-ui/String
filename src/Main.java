//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Задача 1
        System.out.println("Задача 1:");
        String lastName = "Беляков";
        String firstName = "Даниил";
        String middleName = "Александрович";
        String fullName = lastName + " " + firstName + " " +  middleName;
        System.out.println("Ф.И.О. сотрудника — " + fullName);

        //Задача 2
        System.out.println("\nЗадача 2:");
        String uppFullName = fullName.toUpperCase();
        System.out.println("Данные Ф.И.О. сотрудника для заполнения отчета — " + uppFullName);

        //Задача 3
        System.out.println("\nЗадача 3:");
        fullName = "Иванов Семён Семёновичь";
        fullName = fullName.replace("ё", "е");
        fullName = fullName.replace("Ë", "Е");
        System.out.println("Данные Ф. И. О. сотрудника — " + fullName);
    }
}