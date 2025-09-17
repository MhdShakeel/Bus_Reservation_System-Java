import java.util.Scanner;

class ReservationSystem
{
    CustomerNode chead, ctail;  
    BusNode bhead, btail;  
    ResNode rhead, rtail;  
    SeatChangeRequestNode seatChangeFront, seatChangeRear;


    public void init()
    {
        chead = null;
        ctail = null;
        bhead = null;
        btail = null;
        rhead = null;
        rtail = null;
        seatChangeFront = null;
        seatChangeRear = null;

    }

    public void addCustomer()
    {
        Scanner customer = new Scanner(System.in);
        System.out.println("Register Customer");
        System.out.print("Customer ID: ");
        int id = customer.nextInt();
        System.out.print("Customer Name: ");
        String name = customer.next();
        System.out.print("Contact No: ");
        String tel = customer.next();
        System.out.print("Email ID: ");
        String email = customer.next();
        System.out.print("City: ");
        String city = customer.next();
        System.out.print("Age: ");
        int age = customer.nextInt();
        CustomerNode c = new CustomerNode();
        c.custID = id;
        c.name = name;
        c.telno = tel;
        c.email = email;
        c.city = city;
        c.age = age;
        if (chead == null)  
        {
            chead = c;
            ctail = c;
            ctail.next = null;
        }
        else  
        {
            ctail.next = c;
            ctail = c;
            ctail.next = null;
        }
    } 

    public void displayCustomers()
    {
        System.out.println("----------------------");
        System.out.println("Customers List");
        System.out.println("----------------------");
        CustomerNode c = chead;
        while (c!=null)
        {
            System.out.println("ID: "+c.custID);
            System.out.println("Name: "+c.name);
            System.out.println("Contact No: "+c.telno);
            System.out.println("Email ID: "+c.email);
            System.out.println("City: "+c.city);
            System.out.println("Age: "+c.age);
            System.out.println("----------------------");
            c = c.next;
        }
    }

    public void addBus()
    {
        Scanner bus = new Scanner (System.in);
        System.out.println("Register Bus");
        System.out.print("Bus ID: ");
        int id = bus.nextInt();
        System.out.print("Bus Number: ");
        String busnum = bus.next();
        System.out.print("Total Seats: ");
        int total_seats = bus.nextInt();
        System.out.print("Bus Starting Point: ");
        String spoint = bus.next();
        System.out.print("Bus Ending Point: ");
        String epoint = bus.next();
        System.out.print("Departure Time: ");
        String dtime = bus.next();
        System.out.print("Ticket Price: ");
        int ticprice = bus.nextInt();
        BusNode b = new BusNode();
        b.busID = id;
        b.busnum = busnum;
        b.total_seats = total_seats;
        b.startpoint = spoint;
        b.endpoint = epoint;
        b.deptime = dtime;
        b.price = ticprice;
        if (bhead == null) 
        {
            bhead = b;
            btail = b;
            btail.next = null;
        }
    }  

    public void searchBus()
    {
        Scanner obj = new Scanner(System.in);
        System.out.print("Please Enter the Bus ID: ");
        int id = obj.nextInt();
        BusNode b = bhead;
        while(b!=null)
        {
            if (id == b.busID)
            {
                System.out.println("Bus Number: " + b.busnum);
                System.out.println("Number of Total Seats: "+b.total_seats);
                System.out.println("Strating Point: "+b.startpoint);
                System.out.println("Ending Point: "+b.endpoint);
                System.out.println("Departure Time: "+b.deptime);
                System.out.println("Price: "+b.price);
                return;
            }
            else{
                b=b.next;
            }
        }
        System.out.println("Bus Not  Found"); 
    }

    public void reserveseat()
    {
        //input mobile and search customer
        Scanner obj = new Scanner(System.in);
        System.out.print("Customer ID: ");
        int cid = obj.nextInt();
        CustomerNode c = chead;
        boolean found = false;
        while (c!=null)
        {
            if (cid == c.custID)
            {
                System.out.println("Name: " + c.name);
                System.out.println("Contact No: " + c.telno);
                System.out.println("Email: " + c.email);
                System.out.println("City: " + c.city);
                System.out.println("Age: " + c.age);
                found = true;
                break; //exit loop
            }
            else
            {
                c = c.next;
            }
        }
        if (found == false)
        {
            System.out.println("Customer Not Found..");
            return;
        }

        System.out.print("Enter Bus ID for Reserve Seat: ");
        int bid = obj.nextInt();
        BusNode b = bhead;
        found = false;
        while (b!=null)
        {
            if (bid == b.busID)
            {
                System.out.println("Bus Number: " + b.busnum);
                System.out.println("Total Seat: " + b.total_seats);
                System.out.println("Starting Point: " + b.startpoint);
                System.out.println("Ending Point: " + b.endpoint);
                System.out.println("Departure Time: "+ b.deptime);
                System.out.println("Price: " + b.price);
                found = true;
                break;
            }
            else
            {
                b = b.next;
            }
        }
        if (found == false)
        {
            System.out.println("Bus Not Found..");
            return;    
        }

        if (b.total_seats == 0)
        {
            System.out.println("No Seats Available Right Now!");
        }
        else  
        {
            ResNode r = new ResNode();
            r.custID = c.custID;
            r.busID = b.busID;
            r.seat_no = b.total_seats;
            System.out.println("------Customer Details------");
            System.out.println("Seat Reserved for " + c.name);
            System.out.println("Contact No:       " + c.telno);
            System.out.println("Email:            " + c.email);
            System.out.println("City:             " + c.city);
            System.out.println("Age:              " + c.age);
            System.out.println("------Bus Details------");
            System.out.println("Bus ID:           " + b.busID);
            System.out.println("Bus Number:       " + b.busnum);
            System.out.println("Seat No:          " + b.total_seats);
            System.out.println("Starting Point:   " + b.startpoint);
            System.out.println("Ending Point:     " + b.endpoint);
            System.out.println("Departure Time:   "+ b.deptime);
            System.out.println("Price:            " + b.price);
            System.out.println("Seat Reserved Successfully");

            b.total_seats = b.total_seats - 1 ; 

            if (rhead == null) 
            {
                rhead = r;
                rtail = r;
                rtail.next = null;
            }

            else    
            {
                rtail.next = r;
                rtail = r;
                rtail.next = null;
            }
        }
    }   

    public void displayReservation()
    {
        System.out.println("Reservation List");
        ResNode c = rhead;
        while ( c != null)
        {
            System.out.println("Customer ID: "+c.custID + "   --   Bus ID: " + c.busID + "   --   Seat No: " + c.seat_no);
            c = c.next;
        }
    }  


    public void requestSeatChange() 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Customer ID to request seat change: ");
        int cid = sc.nextInt();
        System.out.print("Enter Bus ID: ");
        int bid = sc.nextInt();
        System.out.print("Enter Your Current Seat No: ");
        int currentSeat = sc.nextInt();
        System.out.print("Enter Requested Seat No: ");
        int requestedSeat = sc.nextInt();

        SeatChangeRequestNode node = new SeatChangeRequestNode();
        node.custID = cid;
        node.busID = bid;
        node.currentSeatNo = currentSeat;
        node.requestedSeatNo = requestedSeat;
        node.next = null;

        if (seatChangeFront == null) {
            seatChangeFront = node;
            seatChangeRear = node;
        } else {
            seatChangeRear.next = node;
            seatChangeRear = node;
        }

        System.out.println("Seat change request added to queue.");
    }
    



    public void cancelReservation()
    {
        ResNode r,s;
        s = null;
        r = rhead;
        Scanner obj = new Scanner (System.in);
        System.out.print("Enter Customer ID for Cancel Reservation: ");
        int cid = obj.nextInt();
        while (r!=null)
        {
            if (cid == r.custID)
            {
                if (s == null) 
                    rhead = r.next;
                else
                    s.next = r.next;
                System.out.println("Reservation Deleted for " + r.custID);
                
                SeatChangeRequestNode sc = seatChangeFront;
                SeatChangeRequestNode prevSc = null;
                while (sc != null) {
                if (sc.busID == r.busID && sc.requestedSeatNo == r.seat_no) 
                {
                    ResNode x = rhead, prevx = null;
                    while (x != null) 
                    {
                        if (x.custID == sc.custID && x.busID == sc.busID) {
                            if (prevx == null)
                                rhead = x.next;
                            else
                                prevx.next = x.next;

                            if (x == rtail)
                                rtail = prevx;

                            break;
                        }
                        prevx = x;
                        x = x.next;
                    }

                    ResNode newRes = new ResNode();
                    newRes.custID = sc.custID;
                    newRes.busID = sc.busID;
                    newRes.seat_no = sc.requestedSeatNo;  

                    if (rhead == null) 
                    {
                        rhead = newRes;
                        rtail = newRes;
                        rtail.next = null;
                    } 
                    else 
                    {
                        rtail.next = newRes;
                        rtail = newRes;
                        rtail.next = null;
                    }

                    System.out.println("Seat changed for Customer " + sc.custID +
                           " to requested seat number: " + sc.requestedSeatNo);

                    if (prevSc == null)
                        seatChangeFront = sc.next;
                    else
                        prevSc.next = sc.next;

                    if (sc == seatChangeRear)
                        seatChangeRear = prevSc;

                    return;
                }
                prevSc = sc;
                sc = sc.next;
            }
            return;

            }
            else
            {
                s = r;
                r = r.next;
            }
        }
        System.out.println ("Customer ID Not Found");
    }

    public static void main(String [] args)
    {
        ReservationSystem r1 = new ReservationSystem();

        while(true)
        {
            System.out.println("    ");
            System.out.println("-----BUS RESERVATION SYSTEM-----");
            System.out.println("1 - Initialize");
            System.out.println("2 - Register Customer");
            System.out.println("3 - Display Customer");
            System.out.println("4 - Register Bus");
            System.out.println("5 - Search Bus");
            System.out.println("6 - Make Reservstion");
            System.out.println("7 - Display Reservations");
            System.out.println("8 - Cancel Reservation");
            System.out.println("9 - Request New Seat");
            System.out.println("10 - Exit");
            System.out.print("Enter Choice [1|2|3|4|5|6|7|8|9|10]: ");

            Scanner obj = new Scanner(System.in);
            int choice = obj.nextInt();
            if (choice < 1 || choice > 10)
                System.out.println("Invalid Choice");
            if (choice == 1)
                r1.init();
            if (choice == 2)
                r1.addCustomer();
            if (choice == 3)
                r1.displayCustomers(); 
            if (choice == 4)
                r1.addBus();
            if (choice == 5)
                r1.searchBus();
            if (choice == 6)
                r1.reserveseat();
            if (choice == 7)
                r1.displayReservation();
            if (choice == 8)
                r1.cancelReservation();
            if (choice == 9)
                r1.requestSeatChange();
            if (choice == 10)
                break;
        }
        System.out.println("************END************");
    }
}