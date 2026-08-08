// Hospital.java
import java.util.ArrayList;
import java.util.List;

class Patient {
    private String name;
    private int age;
    private String disease;
    private String bloodGroup;

    public Patient(String name, int age, String disease,String bloodGroup) {
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.bloodGroup=bloodGroup;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }
    public String getBloodGroup() {
        return bloodGroup=bloodGroup;
    }
    @Override
    public String toString() {
        return "Patient{name='" + name + "', age=" + age + ", disease='" + disease + "'}";
    }
    public void getPatientInfo(){
      System.out.println(name);
      System.out.println(age);
      System.out.println(bloodGroup);
      System.out.println(disease);
  }
}

