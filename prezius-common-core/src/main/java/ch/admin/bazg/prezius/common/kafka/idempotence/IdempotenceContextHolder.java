package ch.admin.bazg.prezius.common.kafka.idempotence;


public interface IdempotenceContextHolder {

    String getIdempotenceId();

}
