import java.time.LocalDate;
import java.time.Period;

public class Student implements StudentEducation{
    private String firstName;
    private String lastName;
    private String gender;
    private LocalDate dateOfStart;
    private EducationCenter educationCenter;

    public Student() {
    }

    public Student(String firstName, String lastName,
                   String gender, EducationCenter educationCenter, LocalDate dateOfStart) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.educationCenter = educationCenter;
        this.dateOfStart = dateOfStart;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public LocalDate getDateOfStart() {
        return dateOfStart;
    }

    public void setDateOfStart(LocalDate dateOfStart) {
        this.dateOfStart = dateOfStart;
    }

    public EducationCenter getEducationCenter() {
        return educationCenter;
    }

    public void setEducationCenter(EducationCenter educationCenter) {
        this.educationCenter = educationCenter;
    }

    @Override
    public void StudentEducation() {
        System.out.println("Фамилясы: "+lastName+" аты: "+firstName+" Окуган жайы: "+educationCenter);
    }

    @Override
    public void getStudentsStudyingYear() {
        Period yea = Period.between(dateOfStart,LocalDate.now() );
        System.out.println("Фамилясы: "+lastName+" аты: "+firstName+" ушунча жылданбери окуп жатат: "+yea);

    }

    @Override
    public String toString() {
        return "Student" +
                "\nfirstName=" + firstName +
                "\nlastName=" + lastName +
                "\ngender=" + gender +
                "\ndateOfStart=" + dateOfStart +
                "\neducationCenter=" + educationCenter ;
    }
}
