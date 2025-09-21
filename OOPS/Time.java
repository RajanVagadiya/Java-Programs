package OOPS;

class Time {
    private int hours, mins, secs;

    Time() // !Constructor with no parameter
    {
        hours = mins = secs = 0;
    }

    Time(int hh, int m, int ss) // ! Constructor with 3 parameters
    {
        hours = hh;
        mins = m;
        secs = ss;
    }

    Time add(Time tt2) {
        Time Temp = new Time();
        Temp.secs = secs + tt2.secs; // !add seconds
        Temp.mins = mins + tt2.mins; // ! add minutes
        Temp.hours = hours + tt2.hours; // ! add hours
        if (Temp.secs > 59) // ! seconds overflow check
        {
            Temp.secs = Temp.secs - 60; // adjustment of minutes
            Temp.hours++; // carry hour
        }
        return Temp;
    }

    void display() {
        System.out.println(hours + " : " + mins + " : " + secs);
    }
}

class ReturningObjectsfromMethods {
    public static void main(String[] args) {
        Time t1 = new Time(4, 58, 55);
        Time t2 = new Time(3, 20, 10);
        Time t3;
        t3 = t1.add(t2);
        System.out.print("Time after addition (hh:min:ss) ---->");
        t3.display();
    }
}