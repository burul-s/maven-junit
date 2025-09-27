package models;

public class Email {
    private String emailType;
    private String description;
    private String scheduleFrequency;
    private String sendTime;


    public String getSendTime() {
        return sendTime;
    }

    public void setSendTime(String sendTime) {
        this.sendTime = sendTime;
    }

    public Email(String emailType, String description, String scheduleFrequency, String sendTime) {
        this.emailType = emailType;
        this.description = description;
        this.scheduleFrequency = scheduleFrequency;
        this.sendTime = sendTime;
    }

    public String getEmailType() {
        return emailType;
    }

    public void setEmailType(String emailType) {
        this.emailType = emailType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getScheduleFrequency() {
        return scheduleFrequency;
    }

    public void setScheduleFrequency(String scheduleFrequency) {
        this.scheduleFrequency = scheduleFrequency;
    }
}
