package practice.others.sping7.restclient;

import org.springframework.boot.restclient.RestClientCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientCommonConfig {

  @Bean
  RestClientCustomizer restClientCustomizer() {
    return (RestClient.Builder builder) -> builder.defaultHeader("X-Client-Name", "practice");
  }
}
