package np.np2024.np2024.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    public Long id;

    public String firstName;

    public String lastName;

    public String shortName;

    public String telephoneNumber;

    public String address;

    public String cf;

    public String piva;

    public String note;

    public String doorbellName;

    private String staircaseAndFloor;

    private String logisticNote;

    private String allerg;

    private String internalNote;





    @OneToOne()
    @JoinColumn(name = "order_id", referencedColumnName = "id")
    private Orders order;

    public Customer() {
    }

    public Customer(String shortName) {
        this.shortName = shortName;
    }

    public Customer(String firstName, String lastName, String shortName, String telephoneNumber, String address, String cf, String piva, String note, String doorbellName, String staircaseAndFloor, String logisticNote, String allerg, String internalNote, Orders order) {      
        this.firstName = firstName;
        this.lastName = lastName;
        this.shortName = shortName;
        this.telephoneNumber = telephoneNumber;
        this.address = address;
        this.cf = cf;
        this.piva = piva;
        this.note = note;
        this.doorbellName = doorbellName;
        this.staircaseAndFloor = staircaseAndFloor;
        this.logisticNote = logisticNote;
        this.allerg = allerg;
        this.internalNote = internalNote;
        this.order = order;
    }

   

    public Long getId() {
        return this.id;
    }

    public String getFirst_name() {
        return this.firstName;
    }

    public void setFirst_name(String first_name) {
        this.firstName = first_name;
    }

    public String getLast_name() {
        return this.lastName;
    }

    public void setLast_name(String last_name) {
        this.lastName = last_name;
    }

    public String getShort_name() {
        return this.shortName;
    }

    public void setShort_name(String short_name) {
        this.shortName = short_name;
    }

    public String getTelephone_number() {
        return this.telephoneNumber;
    }

    public void setTelephone_number(String telephone_number) {
        this.telephoneNumber = telephone_number;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCf() {
        return this.cf;
    }

    public void setCf(String cf) {
        this.cf = cf;
    }

    public String getPiva() {
        return this.piva;
    }

    public void setPiva(String piva) {
        this.piva = piva;
    }

    public String getNote() {
        return this.note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getShortName() {
        return this.shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getTelephoneNumber() {
        return this.telephoneNumber;
    }

    public void setTelephoneNumber(String telephoneNumber) {
        this.telephoneNumber = telephoneNumber;
    }

    public String getDoorbellName() {
        return this.doorbellName;
    }

    public void setDoorbellName(String doorbellName) {
        this.doorbellName = doorbellName;
    }

    public String getStaircaseAndFloor() {
        return this.staircaseAndFloor;
    }

    public void setStaircaseAndFloor(String staircaseAndFloor) {
        this.staircaseAndFloor = staircaseAndFloor;
    }

    public String getLogisticNote() {
        return this.logisticNote;
    }

    public void setLogisticNote(String logisticNote) {
        this.logisticNote = logisticNote;
    }

    public String getAllerg() {
        return this.allerg;
    }

    public void setAllerg(String allerg) {
        this.allerg = allerg;
    }

    public String getInternalNote() {
        return this.internalNote;
    }

    public void setInternalNote(String internalNote) {
        this.internalNote = internalNote;
    }

    public Orders getOrder() {
        return this.order;
    }

    public void setOrder(Orders order) {
        this.order = order;
    }


}
