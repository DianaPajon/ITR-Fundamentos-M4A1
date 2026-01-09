package ejercicio.m4a1.mails;

public class SMTPMailSender implements MailSender{
    @Override
    public void sendEmailConfirmation(String text)  {
        System.out.println("Enviando confirmación por correo electrónico...");
    }
}
