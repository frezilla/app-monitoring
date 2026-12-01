package eu.frezilla.tools.appmonitoring.service.user;

public final class ConnectionReport {
    
    private final Record before;
    private final Record currentMonth;
    private final Record currentMonthMinus1;
    private final Record currentMonthMinus2;
    private final Record currentMonthMinus3;
    private final Record currentMonthMinus4;
    private final Record currentMonthMinus5;
    private final Record never;
    
    ConnectionReport(
            long countCurrentMonth, 
            long countCurrentMonthMinus1, 
            long countCurrentMonthMinus2, 
            long countCurrentMonthMinus3, 
            long countCurrentMonthMinus4, 
            long countCurrentMonthMinus5, 
            long countBefore,
            long countNever
    ) {
        before  = new Record(Category.BEFORE, countBefore);
        never   = new Record(Category.NEVER, countNever);
        currentMonth = new Record(Category.CURRENTMONTH, countCurrentMonth);
        currentMonthMinus1 = new Record(Category.CURRENTMONTHMINUS1, countCurrentMonthMinus1);
        currentMonthMinus2 = new Record(Category.CURRENTMONTHMINUS2, countCurrentMonthMinus2);
        currentMonthMinus3 = new Record(Category.CURRENTMONTHMINUS3, countCurrentMonthMinus3);
        currentMonthMinus4 = new Record(Category.CURRENTMONTHMINUS4, countCurrentMonthMinus4);
        currentMonthMinus5 = new Record(Category.CURRENTMONTHMINUS5, countCurrentMonthMinus5);
    }

    public Record getBefore() {
        return before;
    }

    public Record getCurrentMonth() {
        return currentMonth;
    }

    public Record getCurrentMonthMinus1() {
        return currentMonthMinus1;
    }

    public Record getCurrentMonthMinus2() {
        return currentMonthMinus2;
    }

    public Record getCurrentMonthMinus3() {
        return currentMonthMinus3;
    }

    public Record getCurrentMonthMinus4() {
        return currentMonthMinus4;
    }

    public Record getCurrentMonthMinus5() {
        return currentMonthMinus5;
    }

    public Record getNever() {
        return never;
    }
    
    public static enum Category {
        BEFORE,
        CURRENTMONTH,
        CURRENTMONTHMINUS1,
        CURRENTMONTHMINUS2,
        CURRENTMONTHMINUS3,
        CURRENTMONTHMINUS4,
        CURRENTMONTHMINUS5,
        NEVER;
    }
    
    public static record Record(Category category, long count) {
        
        public Record {
            if (category == null) {
                throw new IllegalArgumentException("La catégorie est obligatoire");
            }
            if (count < 0) {
                throw new IllegalArgumentException("Le nombre ne peut pas être inférieure à zéro");
            }
        }
        
    }

}
