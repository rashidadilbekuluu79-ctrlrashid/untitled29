import java.time.LocalDate;

public class School extends EducationCenter{

    public School() {
    }

    public School(String name, String location, String country, int foundationYear, LocalDate foundationDate) {
        super(name, location, country, foundationYear, foundationDate);
    }

    @Override
    public void getInfo() {
        System.out.println("колеж аты: "+getName()+" жайгашкан жери: "+getLocation());
    }
}
