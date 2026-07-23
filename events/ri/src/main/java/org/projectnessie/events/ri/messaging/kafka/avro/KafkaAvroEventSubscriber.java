/*
 * Copyright (C) 2024 Dremio
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.projectnessie.events.ri.messaging.kafka.avro;

import com.example.nessie.events.generated.CommitEvent;
import com.example.nessie.events.generated.MergeEvent;
import com.example.nessie.events.generated.OperationEvent;
import com.example.nessie.events.generated.OperationEventType;
import com.example.nessie.events.generated.ReferenceEvent;
import com.example.nessie.events.generated.ReferenceEventType;
import com.example.nessie.events.generated.TransplantEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.util.Map;
import org.apache.avro.specific.SpecificRecord;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.projectnessie.events.ri.messaging.config.MessagingEventSubscribersConfig;
import org.projectnessie.events.ri.messaging.config.MessagingEventSubscribersConfig.EventSubscriberConfig;
import org.projectnessie.events.ri.messaging.kafka.AbstractKafkaEventSubscriber;
import org.projectnessie.events.spi.EventSubscriber;
import org.projectnessie.model.Content;
import org.projectnessie.model.IcebergTable;
import org.projectnessie.model.IcebergView;

/**
 * An {@link EventSubscriber} that publishes events to a Kafka topic using Avro.
 */
@ApplicationScoped
public class KafkaAvroEventSubscriber extends AbstractKafkaEventSubscriber<SpecificRecord> {

    public static final String CHANNEL = "nessie-kafka-avro";

    /**
     * Constructor required by CDI.
     */
    @SuppressWarnings("unused")
    public KafkaAvroEventSubscriber() {
        super(null, null);
    }

    @Inject
    public KafkaAvroEventSubscriber(@Channel(CHANNEL) Emitter<SpecificRecord> emitter, MessagingEventSubscribersConfig config) {
        super(emitter, config.subscribers().getOrDefault(CHANNEL, EventSubscriberConfig.EMPTY));
    }

    @Override
    public void onCommit(org.projectnessie.events.api.CommitEvent upstreamEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onMerge(org.projectnessie.events.api.MergeEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onTransplant(org.projectnessie.events.api.TransplantEvent event) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onContentStored(org.projectnessie.events.api.ContentStoredEvent upstreamEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, String> contentProperties(Content content) {
        if (content instanceof IcebergTable icebergTable) {
            return Map.of("metadataLocation", icebergTable.getMetadataLocation(), "snapshotId", String.valueOf(icebergTable.getSnapshotId()), "specId", String.valueOf(icebergTable.getSpecId()), "sortOrderId", String.valueOf(icebergTable.getSortOrderId()), "schemaId", String.valueOf(icebergTable.getSchemaId()));
        } else if (content instanceof IcebergView icebergView) {
            return Map.of("metadataLocation", icebergView.getMetadataLocation(), "schemaId", String.valueOf(icebergView.getSchemaId()));
        }
        return Map.of();
    }

    @Override
    public void onContentRemoved(org.projectnessie.events.api.ContentRemovedEvent upstreamEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onReferenceCreated(org.projectnessie.events.api.ReferenceCreatedEvent upstreamEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onReferenceUpdated(org.projectnessie.events.api.ReferenceUpdatedEvent upstreamEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void onReferenceDeleted(org.projectnessie.events.api.ReferenceDeletedEvent upstreamEvent) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
