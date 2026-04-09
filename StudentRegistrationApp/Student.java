package StudentRegistrationApp;

import java.io.Serializable;
import java.time.Year;
import java.util.ArrayList;

public class Student implements Serializable{
    private String id;
    private String name;
    private String gender;
    private ArrayList<String> pl = new ArrayList<>();
    
//    static int counter;
    static int maleCounter;
    static int femaleCounter;
    
    public Student(String name, String gender){
        this.name = name;
        this.gender = gender;
//        String std_id = this.gender.equalsIgnoreCase("male")?"1":"2"; ///////////////////////////
//        this.id = std_id+Year.now().getValue()+String.format("%04d", counter++);
        
        String prefix;
        int currentCount;
        if(this.gender.equalsIgnoreCase("male")){
            prefix = "1";
            currentCount = maleCounter++;
        }else{
            prefix = "2";
            currentCount = femaleCounter++;
        }
        
        this.id = prefix + Year.now().getValue() + String.format("%04d", currentCount);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public ArrayList<String> getPl() {
        return pl;
    }

    public void setPl(ArrayList<String> pl) {
        this.pl = pl;
    }
    
    @Override
    public String toString(){
        return this.name+" - "+this.id;
    }
    
}
