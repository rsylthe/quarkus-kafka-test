package org.acme

import jakarta.enterprise.context.ApplicationScoped
import org.eclipse.microprofile.reactive.messaging.Incoming
import org.eclipse.microprofile.reactive.messaging.Outgoing

@ApplicationScoped
class KafkaProcessor {

  @Incoming("request")
  fun consume(message: String) {
    println("Received: $message")
  }

  @Incoming("process-request")
  @Outgoing("process-response")
  fun process(message: String): String {
    println("Processing: $message")
    return "Processed: $message"
  }
}
