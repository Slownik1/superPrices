package org.example.superprices.email;

import com.mailjet.client.MailjetClient;
import com.mailjet.client.MailjetRequest;
import com.mailjet.client.MailjetResponse;
import com.mailjet.client.ClientOptions;
import com.mailjet.client.errors.MailjetException;
import com.mailjet.client.resource.Emailv31;
import org.example.superprices.dto.PromoPOJO;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmailSender {

    @Value("${mail_api_key}")
    private String mail_api_key;

    @Value("${mail_api_key_secret}")
    private String mail_api_key_secret;

    public void sendSimpleMessage(List<PromoPOJO> listOfPromos) throws MailjetException {

        String emailText = listOfPromos.stream()
                .map(Object::toString)
                .collect(Collectors.joining(""));

        MailjetRequest request;
        MailjetResponse response;

        ClientOptions options = ClientOptions.builder()
                .apiKey(mail_api_key)
                .apiSecretKey(mail_api_key_secret)
                .build();

        MailjetClient client = new MailjetClient(options);

        request = new MailjetRequest(Emailv31.resource)
                .property(Emailv31.MESSAGES, new JSONArray()
                        .put(new JSONObject()
                                .put(Emailv31.Message.FROM, new JSONObject()
                                        .put("Email", "testypopolsku@gmail.com")
                                        .put("Name", "Nowe promocje"))
                                .put(Emailv31.Message.TO, new JSONArray()
                                        .put(new JSONObject()
                                                .put("Email", "dawid1bialek@gmail.com")
                                                .put("Name", "You")))
                                .put(Emailv31.Message.SUBJECT, "New promos")
                                .put(Emailv31.Message.TEXTPART, "Nowe promocje ")
                                .put(Emailv31.Message.HTMLPART, emailText)));
        response = client.post(request);
        System.out.println(response.getStatus());
        System.out.println(response.getData());

    }

}
