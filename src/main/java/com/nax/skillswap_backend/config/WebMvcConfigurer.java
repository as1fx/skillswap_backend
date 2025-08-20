//import org.springframework.context.annotation.Bean;
//import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//// Add this to your main application class or a config class
//@Bean
//public WebMvcConfigurer webMvcConfigurer() {
//    return new WebMvcConfigurer() {
//        @Override
//        public void addResourceHandlers(ResourceHandlerRegistry registry) {
//            // Prevent Spring from trying to handle API paths as static resources
//            registry.addResourceHandler("/auth/**")
//                    .addResourceLocations("classpath:/static/")
//                    .resourceChain(false);
//        }
//    };
//}