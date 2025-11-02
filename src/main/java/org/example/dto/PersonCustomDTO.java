package org.example.dto;

public class PersonCustomDTO {

    private long idDTO;
    private String nameDTO;
    private String lastnameDTO;
    private String emailDTO;
    private byte ageDTO;
    private Character genderDTO;

    public PersonCustomDTO(long idDTO, String nameDTO, String lastnameDTO, String emailDTO, byte ageDTO, Character genderDTO) {
        this.idDTO = idDTO;
        this.nameDTO = nameDTO;
        this.lastnameDTO = lastnameDTO;
        this.emailDTO = emailDTO;
        this.ageDTO = ageDTO;
        this.genderDTO = genderDTO;
    }

    public PersonCustomDTO() {
    }

    public long getIdDTO() {
        return idDTO;
    }

    public void setIdDTO(long idDTO) {
        this.idDTO = idDTO;
    }

    public String getNameDTO() {
        return nameDTO;
    }

    public void setNameDTO(String nameDTO) {
        this.nameDTO = nameDTO;
    }

    public String getLastnameDTO() {
        return lastnameDTO;
    }

    public void setLastnameDTO(String lastnameDTO) {
        this.lastnameDTO = lastnameDTO;
    }

    public String getEmailDTO() {
        return emailDTO;
    }

    public void setEmailDTO(String emailDTO) {
        this.emailDTO = emailDTO;
    }

    public byte getAgeDTO() {
        return ageDTO;
    }

    public void setAgeDTO(byte ageDTO) {
        this.ageDTO = ageDTO;
    }

    public Character getGenderDTO() {
        return genderDTO;
    }

    public void setGenderDTO(Character genderDTO) {
        this.genderDTO = genderDTO;
    }

    @Override
    public String toString() {
        return "PersonCustomDTO{" +
                "idDTO=" + idDTO +
                ", nameDTO='" + nameDTO + '\'' +
                ", lastnameDTO='" + lastnameDTO + '\'' +
                ", emailDTO='" + emailDTO + '\'' +
                ", ageDTO=" + ageDTO +
                ", genderDTO=" + genderDTO +
                '}';
    }
}
