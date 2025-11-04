import java.time.LocalDate;

public class College extends EducationCenter{

    public College() {
    }


    public College(String name, String location, String country, int foundationYear, LocalDate foundationDate) {
        super(name, location, country, foundationYear, foundationDate);
    }

    @Override
    public void getInfo() {
        System.out.println("колеж аты: "+getName()+" жайгашкан жери: "+getLocation());
    }
}
