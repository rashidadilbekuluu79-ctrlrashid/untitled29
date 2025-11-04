import java.time.LocalDate;

public abstract class EducationCenter {
    private String name;
    private String location;
    protected String country;
    protected LocalDate foundationDate;
    protected int foundationYear;

    public EducationCenter() {
    }

    public EducationCenter(String name, String location, String country,
                           int foundationYear, LocalDate foundationDate) {
        this.name = name;
        this.location = location;
        this.country = country;
        this.foundationYear = foundationYear;
        this.foundationDate = foundationDate;
    }

    public int getFoundationYear() {
        return foundationYear;
    }

    public void setFoundationYear(int foundationYear) {
        this.foundationYear = foundationYear;
    }

    public LocalDate getFoundationDate() {
        return foundationDate;
    }

    public void setFoundationDate(LocalDate foundationDate) {
        this.foundationDate = foundationDate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract void getInfo();

    @Override
    public String toString() {
        return "EducationCenter{" +
                "\nname=" + name +
                "\nlocation=" + location +
                "\ncountry=" + country +
                "\nfoundationDate=" + foundationDate +
                "\nfoundationYear=" + foundationYear;
    }
}
