package ua.edu.ucu.apps.orders.mail;

/** TODO: see MailTest and the README for the subject and the text. */
public class BirthdayMail implements MailTemplate {
    @Override
    public Mail create(Client client) {
        String subject = "Happy birthday, " + client.getName() + "!";
        String body = MailTemplate.greeting(client) + "\nWishing you a wonderful birthday!";
        return new Mail(client.getEmail(), subject, body);
    }
}
