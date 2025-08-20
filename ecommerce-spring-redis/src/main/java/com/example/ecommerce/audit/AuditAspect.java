package com.example.ecommerce.audit;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.RecordId;
import org.springframework.data.redis.connection.stream.StreamRecords;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;

@Aspect
@Component
@RequiredArgsConstructor
@EnableAspectJAutoProxy
public class AuditAspect {
  private final StringRedisTemplate redis;
  private final ObjectMapper mapper = new ObjectMapper();

  @AfterReturning("@annotation(com.example.ecommerce.audit.Audited) && args(entity,..)")
  public void afterChange(JoinPoint jp, Object entity) {
    try {
      Map<String, String> payload = Map.of(
        "entity", entity.getClass().getSimpleName(),
        "method", jp.getSignature().getName(),
        "json", mapper.writeValueAsString(entity)
      );
      MapRecord<String, String, String> rec = StreamRecords.mapBacked(payload).withStreamKey("stream:audit");
      RecordId id = redis.opsForStream().add(rec);
    } catch (Exception ignored) {}
  }
}
