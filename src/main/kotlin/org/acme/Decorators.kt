package org.acme

import io.github.oshai.kotlinlogging.KotlinLogging
import io.smallrye.mutiny.Multi
import io.smallrye.reactive.messaging.PublisherDecorator
import io.smallrye.reactive.messaging.SubscriberDecorator
import jakarta.enterprise.context.ApplicationScoped
import org.eclipse.microprofile.reactive.messaging.Message

@ApplicationScoped
class PubDecorator : PublisherDecorator {
  private val logger = KotlinLogging.logger { }

  override fun decorate(
    publisher: Multi<out Message<*>?>?,
    channelName: List<String?>?,
    isConnector: Boolean
  ): Multi<out Message<*>?>? {
    logger.info { "PublisherDecorator.decorate called for channelName=$channelName, isConnector=$isConnector" }
    return publisher
  }
}

@ApplicationScoped
class SubDecorator : SubscriberDecorator {
  private val logger = KotlinLogging.logger { }

  override fun decorate(
    toBeSubscribed: Multi<out Message<*>?>?,
    channelName: List<String?>?,
    isConnector: Boolean
  ): Multi<out Message<*>?>? {
    logger.info { "SubscriberDecorator.decorate called for channelName=$channelName, isConnector=$isConnector" }
    return toBeSubscribed
  }
}
