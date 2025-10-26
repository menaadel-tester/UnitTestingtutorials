package birthdayfunctions;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class BirthDayFunction {


    public String calculateTheBirtdate(String currentdate, String dateofbirth) {


        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate current = LocalDate.parse(currentdate, formatter);
        LocalDate birthDate = LocalDate.parse(dateofbirth, formatter);
        long ageInYears = ChronoUnit.YEARS.between(current, birthDate);
        return String.valueOf(ageInYears);


    }

}