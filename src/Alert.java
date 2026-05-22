public class Alert {

    private String type;
    private String ip;
    private String severity;
    private String message;

    public Alert(String type,
                 String ip,
                 String severity,
                 String message) {

        this.type = type;
        this.ip = ip;
        this.severity = severity;
        this.message = message;
    }

    public String getIp() {
        return ip;
    }

    @Override
    public String toString() {

        return "[" + severity + "] "
                + type
                + " | IP: " + ip
                + " | " + message;
    }
}