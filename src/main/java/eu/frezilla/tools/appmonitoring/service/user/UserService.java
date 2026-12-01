package eu.frezilla.tools.appmonitoring.service.user;

import eu.frezilla.tools.appmonitoring.domain.DateRange;
import eu.frezilla.tools.appmonitoring.domain.User;
import eu.frezilla.tools.appmonitoring.repository.UserRepository;
import eu.frezilla.tools.appmonitoring.service.Service;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserService extends Service {
    
    private final UserRepository userRepository = new UserRepository();

    public AccountStatusReport generateAccountStatusReport() {
        LocalDate inactiveDate = LocalDate.now().minus(3, ChronoUnit.MONTHS);
        
        List<User> users = userRepository.findAll();
        
        long totalUsers = users.size();
        long nbDisabled = users.stream().filter(u -> !u.isValid()).count();
        long nbActive = users.stream().filter(u -> u.isValid() && u.getLastLoginDate().isAfter(inactiveDate)).count();
        long nbInactive = totalUsers - nbDisabled - nbActive;
        
        return new AccountStatusReport(nbActive, nbInactive, nbDisabled);
    }
    
    public ConnectionReport generateConnectionReport() {
        List<User> users = userRepository.findAll();
        List<User> validUsers = users.stream().filter(u -> u.isValid()).collect(Collectors.toList());
                
        LocalDate now = LocalDate.now();
        LocalDate startMonth = LocalDate.of(now.getYear(), now.getMonth(), 1);
        LocalDate startDate = startMonth.minusMonths(5);
        
        List<DateRange> dateRanges = new ArrayList<>();
        startDate
                .datesUntil(startMonth, Period.ofMonths(1))
                .collect(Collectors.toList())
                .forEach(t -> {
                    dateRanges.add(
                            new DateRange(
                                    t,
                                    t.plusMonths(1).minusDays(1)
                            )
                    );
                });
        dateRanges.add(
                new DateRange(
                        startMonth,
                        startMonth.plusMonths(1).minusDays(1)
                )
        );

        long neverLogged = validUsers.stream().filter(u -> u.getLastLoginDate() == null).count();
        long[] monthsLogged = new long[6];
        for (int i = 0; i < 6; i++) {
            DateRange dr = dateRanges.get(i);
            monthsLogged[i] = validUsers.stream().filter(u -> dr.contains(u.getLastLoginDate())).count();
        }
        long beforeLogged = validUsers.stream().filter(u -> u.getLastLoginDate() != null && u.getLastLoginDate().isBefore(startDate)).count();
        
        
        return new ConnectionReport(
                monthsLogged[5],
                monthsLogged[4],
                monthsLogged[3],
                monthsLogged[2],
                monthsLogged[1],
                monthsLogged[0],
                beforeLogged,
                neverLogged
        );
    }
    
    
}
