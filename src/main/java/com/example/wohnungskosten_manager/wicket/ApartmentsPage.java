package com.example.wohnungskosten_manager.wicket;

import org.apache.wicket.markup.html.WebPage;
import org.apache.wicket.markup.html.basic.Label;
import com.example.wohnungskosten_manager.dto.ApartmentRequestDto;
import com.example.wohnungskosten_manager.model.Apartment;
import com.example.wohnungskosten_manager.service.ApartmentService;
import org.apache.wicket.ajax.AjaxRequestTarget;
import org.apache.wicket.ajax.markup.html.AjaxLink;
import org.apache.wicket.markup.html.form.Form;
import org.apache.wicket.markup.html.form.NumberTextField;
import org.apache.wicket.markup.repeater.Item;
import org.apache.wicket.markup.repeater.RefreshingView;
import org.apache.wicket.model.IModel;
import org.apache.wicket.model.Model;
import org.apache.wicket.model.PropertyModel;
import org.apache.wicket.spring.injection.annot.SpringBean;
import org.apache.wicket.markup.html.form.TextField;


import java.time.LocalDate;
import java.util.Iterator;

public class ApartmentsPage extends WebPage  {

    @SpringBean
    private ApartmentService service;
    private static final String DESCRIPTION = "description";
    private static final String AMOUNT = "amount";
    private static final String CATEGORY = "category";

    private final IModel<ApartmentRequestDto> formModel =
            new Model<>(new ApartmentRequestDto(LocalDate.now(), "RENT", "", 0, "default", null, "user-1"));

    public ApartmentsPage() {
        add(new RefreshingView<Apartment>("rows") {
            @Override
            protected Iterator<IModel<Apartment>> getItemModels() {
                return service.getEntries().stream()
                        .map(apartment -> (IModel<Apartment>) new Model<>(apartment))
                        .iterator();
            }

            @Override
            protected void populateItem(Item<Apartment> item) {
                Apartment a = item.getModelObject();
                item.add(new Label("date", a.getDate().toString()));
                item.add(new Label("type", a.getType()));
                item.add(new Label(DESCRIPTION, a.getDescription()));
                item.add(new Label(AMOUNT, String.valueOf(a.getAmount())));
                item.add(new Label(CATEGORY, a.getCategory()));
                item.add(new AjaxLink<Void>("del") {
                    @Override
                    public void onClick(AjaxRequestTarget target) {
                        service.deleteEntry(a.getId());
                        target.add(getPage());
                    }
                });
            }
        }.setOutputMarkupId(true));

        Form<ApartmentRequestDto> form = new Form<>("form", formModel) {
            @Override
            protected void onSubmit() {
                service.saveEntry(getModelObject());
                formModel.setObject(new ApartmentRequestDto(LocalDate.now(), "RENT", "", 0, "default", null, "user-1"));
            }
        };
        form.add(new TextField<>("date", new PropertyModel<>(formModel, "date"), LocalDate.class).setRequired(true));
        form.add(new TextField<String>("type", new PropertyModel<>(formModel, "type")).setRequired(true));
        form.add(new TextField<String>(DESCRIPTION, new PropertyModel<>(formModel, DESCRIPTION)).setRequired(true));
        form.add(new TextField<>(CATEGORY, new PropertyModel<>(formModel, CATEGORY)));
        form.add(new TextField<>("userId", new PropertyModel<>(formModel, "userId")).setRequired(true));
        form.add(new NumberTextField<Integer>(AMOUNT, new PropertyModel<>(formModel, AMOUNT)).setRequired(true));
        add(form);
    }
}
