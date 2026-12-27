public class TheCourse {
    private String thecousecode;
    private int credits;
    private char grade;
    double point=0,weight=0;
public TheCourse(String c,int cd,char g){
    this.thecousecode=c;
    this.credits=cd;
    this.grade=g;
    if(credits<=0){
        this.credits=0;}
    if(grade!='C'&& grade!='A'&& grade!='D' && grade!='B'){
        this.grade='f';}}
    public String getThecousecode() {
    return thecousecode;
    }
    public int getCredits() {
    return credits;}
    public char getGrade() {
    return grade;
    }
    public void weight(){
    switch (grade) {
        case 'A': point=4.0;break;
        case 'B': point=3.0;break;
        case 'C': point=2.0;break;
        case 'D': point=1.0;break;
        case 'F': point=0.0;break;
    }
weight= credits*point;
    }
    public void printinfio(){
    System.out.println("Code: "+thecousecode);
    System.out.println("Credits: "+credits);
    System.out.println("Grade: "+grade);

    }

    }






