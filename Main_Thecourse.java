public class Main_Thecourse {
    public void main(String[] args){

        TheCourse c1 =new TheCourse("ITCS113",5,'A');
        TheCourse c2=new TheCourse("PHYSC101",2,'C');

        int newcreadit=0,newcredithu=0,gpa=0;
        newcreadit= c1.getCredits()-2;
newcredithu=c2.getCredits()+2;

        System.out.println("code:"+(c1.getThecousecode()));
        System.out.println("creadit:"+newcreadit);
        System.out.println("grade:"+(c1.getGrade()));
        System.out.println("code:"+(c2.getThecousecode()));
        System.out.println("credit:"+newcredithu);
        System.out.println("Grade:"+ (c2.getGrade()));


System.out.println("GPA:" + (gpa=c1.getGrade()+c2.getGrade()/newcreadit+newcredithu));
    }


}
