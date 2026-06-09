class Student{
    int stdno;
    String name;
    String section;
    
    Student(){
        System.out.println("******");
        stdno = 102768;
        name = "Ritvik";
        section = "A";
    }
    
    void displayDetails(){
        System.out.println(stdno + "|" + name + "|" + section);
    }
}
class acp{
    public static void main(String[] args){
        Student std1 = new Student();
        Student std2 = new Student();
        Student std3 = new Student();
        
        std1.displayDetails();
        std2.displayDetails();
        std3.displayDetails();
    }
}