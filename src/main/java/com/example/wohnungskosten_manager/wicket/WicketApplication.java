package com.example.wohnungskosten_manager.wicket;

import com.example.wohnungskosten_manager.page.ApartmentsPage;
import com.example.wohnungskosten_manager.page.RegistrationPage;
import org.springframework.context.ApplicationContext;
import org.apache.wicket.Page;
import org.apache.wicket.protocol.http.WebApplication;
import org.apache.wicket.spring.injection.annot.SpringComponentInjector;

public class WicketApplication extends WebApplication {

    private final ApplicationContext applicationContext;

    public WicketApplication(ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }

    @Override
    public Class<? extends Page> getHomePage() {
        return ApartmentsPage.class;
    }

    @Override
    public void init() {
        super.init();
        getComponentInstantiationListeners().add(new SpringComponentInjector(this, applicationContext));
        mountPage("/ui", ApartmentsPage.class);
        mountPage("/register", RegistrationPage.class);
    }
}
