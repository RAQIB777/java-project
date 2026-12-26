import java.util.*;
import java.time.*;

public class gym {
    static Scanner sc=new Scanner(System.in);
    static ArrayList<Member> members=new ArrayList<>();
    static ArrayList<Trainer> trainers=new ArrayList<>();
    static ArrayList<Payment> payments=new ArrayList<>();
    static ArrayList<String> attendance=new ArrayList<>();

    static class Member {
        int id,plan; String name,phone; LocalDate expiry; boolean paid;
        Member(int id,String n,String ph,int p,LocalDate e,boolean pd){
            this.id=id;name=n;phone=ph;plan=p;expiry=e;paid=pd;
        }
        void show(){
            System.out.println(id+" | "+name+" | "+phone+" | Plan "+plan+
                    " | Expiry "+expiry+" | "+(paid?"Paid":"Pending"));
        }
    }

    static class Trainer {
        int id; String name,spec;
        Trainer(int i,String n,String s){id=i;name=n;spec=s;}
        void show(){System.out.println(id+" | "+name+" | "+spec);}
    }

    static class Payment {
        int id; double amount;
        Payment(int i,double a){id=i;amount=a;}
        void show(){System.out.println("Member "+id+" | ₹"+amount+" | "+LocalDate.now());}
    }

    public static void main(String[] args){
        System.out.println("===== GYM MANAGEMENT SYSTEM =====");
        System.out.print("Username: "); String u=sc.nextLine();
        System.out.print("Password: "); String p=sc.nextLine();

        if(!u.equals("admin")||!p.equals("1234")){
            System.out.println("Invalid Login!"); return;
        }

        while(true){
            System.out.println("\n1.Add Member  2.View Members  3.Search");
            System.out.println("4.Delete  5.Attendance  6.Payment");
            System.out.println("7.Add Trainer  8.View Trainers  9.Reports  10.Exit");
            System.out.print("Choice: "); int c=getInt();

            switch(c){
                case 1->addMember(); case 2->viewMembers();
                case 3->searchMember(); case 4->deleteMember();
                case 5->attendance(); case 6->payment();
                case 7->addTrainer(); case 8->viewTrainers();
                case 9->reports();
                case 10->{System.out.println("Thank you!");return;}
                default->System.out.println("Invalid choice!");
            }
        }
    }

    static void addMember(){
        int id=members.size()+1;
        System.out.print("Name: "); String n=sc.nextLine();
        System.out.print("Phone: "); String ph=sc.nextLine();

        System.out.println("1.Monthly ₹1000  2.Quarterly ₹2500  3.Yearly ₹8000");
        System.out.print("Select plan: "); int plan=getInt();

        if(plan<1||plan>3){
            System.out.println("Invalid membership plan!"); return;
        }

        int months=plan==1?1:plan==2?3:12;
        double amount=plan==1?1000:plan==2?2500:8000;

        System.out.print("Payment completed? (yes/no): ");
        String pay=sc.nextLine();
        if(!pay.equalsIgnoreCase("yes")&&!pay.equalsIgnoreCase("no")){
            System.out.println("Enter only yes or no!"); return;
        }

        boolean paid=pay.equalsIgnoreCase("yes");
        LocalDate expiry=LocalDate.now().plusMonths(months);
        members.add(new Member(id,n,ph,plan,expiry,paid));
        if(paid) payments.add(new Payment(id,amount));
        System.out.println("Member added successfully!");
    }

    static void viewMembers(){
        if(members.isEmpty()){System.out.println("No members found.");return;}
        System.out.println("\nID | NAME | PHONE | PLAN | EXPIRY | PAYMENT");
        for(Member m:members)m.show();
    }

    static void searchMember(){
        System.out.print("Member ID: "); int id=getInt();
        for(Member m:members)if(m.id==id){m.show();return;}
        System.out.println("Member not found!");
    }

    static void deleteMember(){
        System.out.print("Member ID: "); int id=getInt();
        Iterator<Member> i=members.iterator();
        while(i.hasNext())if(i.next().id==id){
            i.remove();System.out.println("Member deleted.");return;
        }
        System.out.println("Member not found!");
    }

    static void attendance(){
        System.out.print("Member ID: "); int id=getInt();
        for(Member m:members)if(m.id==id){
            if(m.expiry.isBefore(LocalDate.now())){
                System.out.println("Membership expired!");return;
            }
            attendance.add("Member "+id+" - "+LocalDate.now());
            System.out.println("Attendance recorded.");return;
        }
        System.out.println("Member not found!");
    }

    static void payment(){
        System.out.print("Member ID: "); int id=getInt();
        for(Member m:members)if(m.id==id){
            System.out.print("Amount: ₹"); double a=getDouble();
            payments.add(new Payment(id,a));m.paid=true;
            System.out.println("Payment recorded.");return;
        }
        System.out.println("Member not found!");
    }

    static void addTrainer(){
        int id=trainers.size()+1;
        System.out.print("Trainer name: "); String n=sc.nextLine();
        System.out.print("Specialization: "); String s=sc.nextLine();
        trainers.add(new Trainer(id,n,s));
        System.out.println("Trainer added.");
    }

    static void viewTrainers(){
        if(trainers.isEmpty()){System.out.println("No trainers found.");return;}
        System.out.println("\nID | NAME | SPECIALIZATION");
        for(Trainer t:trainers)t.show();
    }

    static void reports(){
        int active=0,expired=0; double revenue=0;
        for(Member m:members)
            if(m.expiry.isBefore(LocalDate.now()))expired++;else active++;
        for(Payment p:payments)revenue+=p.amount;

        System.out.println("\n===== GYM REPORT =====");
        System.out.println("Members: "+members.size());
        System.out.println("Active: "+active+" | Expired: "+expired);
        System.out.println("Trainers: "+trainers.size());
        System.out.println("Attendance: "+attendance.size());
        System.out.println("Revenue: ₹"+revenue);
    }

    static int getInt(){
        while(true)try{return Integer.parseInt(sc.nextLine());}
        catch(Exception e){System.out.print("Enter valid number: ");}
    }

    static double getDouble(){
        while(true)try{return Double.parseDouble(sc.nextLine());}
        catch(Exception e){System.out.print("Enter valid amount: ");}
    }
}

 