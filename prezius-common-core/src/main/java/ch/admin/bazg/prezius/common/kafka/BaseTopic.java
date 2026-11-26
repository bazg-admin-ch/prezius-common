package ch.admin.bazg.prezius.common.kafka;

/**
 * The BaseTopic needs to be used for every topic which is send and consumed.
 * It checks if the requested topic does exist in the current (cloud) kafka cluster.
 */
public interface BaseTopic {

    String getTopicName();

}
