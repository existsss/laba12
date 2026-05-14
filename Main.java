import java.util.Scanner;
interface UserInterface{
    void setLogin(String login);
    String getLogin();
    void setPassword(String password);
    String getPassword();
}
abstract class People implements UserInterface{
    String FIO;
    int age;
    String prof;
    String login;
    String password;
    public People(String FIO,int age,String prof,String login,String password){
        this.FIO=FIO;
        this.age=age;
        this.prof=prof;
        this.login=login;
        this.password=password;
    }
    @Override
    public void setLogin(String login){this.login=login; }
    @Override
    public void setPassword(String password) { this.password=password;}
    @Override
    public String getLogin(){return login;}
    @Override
    public String getPassword(){return password;}

    public String getFIO(){return this.FIO;}
    public int getAge(){return this.age;}
    public abstract String getProf();
    public void setFIO(String FIO){this.FIO=FIO;}
    public void setAge(int age){this.age=age;}
    public void setProf(String prof){this.prof=prof;}
    public void printInfo(){System.out.printf("ФИО: %s\nВозраст: %d\nДолжность: %s\nЛогин: %s\nПароль: %s\n",getFIO(),getAge(),getProf(),getLogin(),getPassword());}
}
class Student extends People{
    public Student(String FIO,int age,String prof,String login,String password){
        super(FIO,age,prof,login,password);
    }
    public String getProf(){return "Student";}
}
class Teacher extends People{
    public Teacher(String FIO,int age,String prof,String login,String password){
        super(FIO,age,prof,login,password);
    }
    public String getProf(){return "Teacher";}
}
public class Main{
    static void main(String[]args) {
        Teacher[] teachers=new Teacher[2];
        teachers[0]=new Teacher("Levin I.V.",44,"Teacher","pev994","dtr29483lp");
        teachers[1]=new Teacher("Derden T.B.",30, "Teacher","tder","ilp837112");
        Student[]students=new Student[3];
        students[0]=new Student("Filimonov R.R.",20,"Student","filim94","twer778lkm");
        students[1]=new Student("Shin L.D.",24, "Student","prmb55","erlsl3!ss");
        students[2]=new Student("Yurin B.B.",23,"Student","iuyty","ghopp99");
        Scanner scan=new Scanner(System.in);
        System.out.printf("Введите ФИО студента:");
        students[2].setFIO(scan.nextLine());
        System.out.printf("Введите возраст студента:");
        students[2].setAge(scan.nextInt());
        scan.nextLine();
        students[2].setProf("Student");
        System.out.printf("Введите логин студента:");
        students[2].setLogin(scan.nextLine());
        System.out.printf("Введите пароль студента:");
        students[2].setPassword(scan.nextLine());
        System.out.println();
        for(int i=0;i<2;i++) {
            teachers[i].printInfo();
            System.out.println();
        }
        for(int i=0;i<3;i++) {
            students[i].printInfo();
            System.out.println();
        }
    }
}