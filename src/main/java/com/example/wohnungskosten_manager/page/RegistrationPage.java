package com.example.wohnungskosten_manager.page;

import com.example.wohnungskosten_manager.model.User;
import com.example.wohnungskosten_manager.service.UserService;
import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.markup.html.basic.Label;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.PasswordTextField;
import org.apache.wicket.markup.html.form.TextField;
import org.apache.wicket.markup.html.panel.FeedbackPanel;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.spring.injection.annot.SpringBean;

/**
 * Simple registration UI built with Apache Wicket.
 * Exposes a form to create a new user with name, login and password.
 */
public class RegistrationPage extends WebPage {

    @SpringBean
    private UserService userService;

    private final IModel<User> formModel = new Model<>(new User());

    public RegistrationPage() {
        add(new Label("title", Model.of("Registration")));
        add(new FeedbackPanel("feedback"));

        Form<User> form = new Form<>("form", formModel) {
            @Override
            protected void onSubmit() {
                User user = getModelObject();
                if (user.getLogin() == null || user.getLogin().isBlank() || user.getPassword() == null || user.getPassword().isBlank()) {
                    error("you should provide both username and password");
                    return;
                }
                if (userService.isUserExist(user.getLogin())) {
                    error("User with this login already exist");
                    return;
                }
                userService.registerUser(user);
                info("register successful");
                formModel.setObject(new User());
            }
        };

        form.add(new TextField<>("login", new PropertyModel<>(formModel, "login")).setRequired(true));
        form.add(new PasswordTextField("password", new PropertyModel<>(formModel, "password")).setRequired(true));

        add(form);
    }
}
