//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Уважаемый наставник представляю Вашему вниманию домашнее задание "
                + "к уроку за 10 марта 2026г. ");
        System.out.println();

        System.out.println("Задача №1 ");
        String firstName = "Ivanov";
        String middleName = "Ivan";
        String lastName = "Ivanovich";
        String fullName = firstName + " " + middleName + " " + lastName;
        System.out.println("Ф. И. О. сотрудника —" + fullName);

        System.out.println();
        System.out.println("Задача №2 ");
        System.out.println("Ф. И. О. сотрудника для заполнения отчета—" + fullName.toUpperCase());

        System.out.println();
        System.out.println("Задача №3 ");
        fullName = "Иванов Семён Семёнович";
        System.out.println("Ф. И. О. сотрудника —" + fullName.replace("ё", "е"));

    }
}