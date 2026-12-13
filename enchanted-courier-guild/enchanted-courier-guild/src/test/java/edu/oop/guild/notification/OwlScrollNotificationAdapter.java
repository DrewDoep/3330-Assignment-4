package edu.oop.guild.notification;

import java.util.Objects;
import edu.oop.guild.model.DeliveryPlan;

public class OwlScrollNotificationAdapter implements NotificationChannel {

    private final LegacyOwlScroll owlScroll;

    public OwlScrollNotificationAdapter(LegacyOwlScroll owlScroll) {
        this.owlScroll = Objects.requireNonNull(owlScroll);
    }

    @Override
    public String send(DeliveryPlan plan) {
        Objects.requireNonNull(plan);

        String recipient = plan.getRequest()
                .getDestinationRealm().displayName();

        String message = plan.summary();

        return owlScroll.dispatchScroll(recipient, message);
    }
}
