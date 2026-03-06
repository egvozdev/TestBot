package simplebot;


import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class Bot extends TelegramLongPollingBot {



    @Override
    public String getBotUsername() {
        return "evgTestBot";
    }

    @Override
    public String getBotToken() {
        return "7715127668:AAHAofuoR1-ps1_Go1EDqZ0jQ0EX30o9XNo";
    }

    @Override
    public void onUpdateReceived(Update update) {
        var msg = update.getMessage();
        var user = msg.getFrom();

        System.out.println(user.getFirstName() + " wrote " + msg.getText());
        if(msg.isCommand()){
            if(msg.getText().equals("/echotest")) {
                this.sendText((long)253096122, "Hello World!");  //If the command was /scream, we switch gears
                System.out.println(" Get command");
            }

            return;                                     //We don't want to echo commands, so we exit
        }
    }

    public void sendText(Long who, String what){
        SendMessage sm = SendMessage.builder()
                .chatId(who.toString()) //Who are we sending a message to
                .text(what).build();    //Message content
        try {
            execute(sm);                        //Actually sending the message
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);      //Any error will be printed here
        }


    }

}