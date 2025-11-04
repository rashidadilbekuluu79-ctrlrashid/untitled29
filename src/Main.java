import java.time.LocalDate;

public class Main {
    public static void main (String[] args){

        EducationCenter school =
                new School("№5 мектеп","Бишкек","Еыргызстан",1995, LocalDate.of(1995,1,1));
        EducationCenter university =
                new University("КТУ Манас","Бишкек","Кыргызстан",1997,LocalDate.of(1997,3,1));
        EducationCenter college =
                new College("Айти коллеж","Бишкек","Кыргызстан",2001,LocalDate.of(2001,6,1));


        /** Эжеке мен бужкта Интернтен кочурдум Аты фамилясы чыныгы емес **/

        Student student1 = new Student("Рашид","Адилбек улуу","M",university,LocalDate.of(2025,9,8));
        Student student2 = new Student("Айбек", "Кадыров", "М",school,LocalDate.of(2025,9,8));
        Student student3 = new Student("Сабина", "Асанбекова", "Ж",college,LocalDate.of(2025,9,8));
        Student student4 = new Student("Руслан", "Мамбетов", "М",school,LocalDate.of(2025,9,8));
        Student student5 = new Student("Чолпон", "Нурланова", "Ж",university,LocalDate.of(2025,9,8));
        Student student6 = new Student("Джон", "Смит", "М",college,LocalDate.of(2025,9,8));
        Student student7 = new Student("Айгерим", "Темирбекова", "Ж",university,LocalDate.of(2025,9,8));
        Student student8 = new Student("Эрмек", "Жумалиев", "М",school,LocalDate.of(2025,9,8));
        Student student9 = new Student("Мария", "Иванова", "Ж",college,LocalDate.of(2025,9,8));
        Student student10 = new Student("Канат", "Усенов", "М",college,LocalDate.of(2025,9,8));
        
        Student[] students = {student1,student2,student3,student4,student5,student6,student7,student8,student9,student10};

        for (Student student: students) {
            System.out.println(student.toString());
            System.out.println();
            
        }
        System.out.println();
    }
}