package apap.tk.sirekrutmen.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.security.core.userdetails.UserDetailsService;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig extends WebSecurityConfigurerAdapter {
    @Override
    protected void configure(HttpSecurity http) throws Exception{
        http.
                authorizeRequests()
                .antMatchers("/css/**").permitAll()
                .antMatchers("/js/**").permitAll()
                .antMatchers("/lowongan/create/**").hasAnyAuthority("Staff Rekrutmen", "Kepala Bagian", "Kepala Departemen HR")
                .antMatchers("/lowongan/create").hasAnyAuthority("Staff Rekrutmen", "Kepala Bagian", "Kepala Departemen HR")
                .antMatchers("/lowongan/update/**").hasAnyAuthority("Staff Rekrutmen", "Kepala Bagian", "Kepala Departemen HR")
                .antMatchers("/lowongan/delete/**").hasAnyAuthority("Kepala Bagian", "Kepala Departemen HR")
                .antMatchers("/lowongan/view-all").hasAnyAuthority("Kepala Departemen HR, Kepala Bagian, Staff Rekrutmen, Pelamar")
                .antMatchers("/lamaran/create/**").hasAnyAuthority("Pelamar")
                .antMatchers("/lamaran/update/**").hasAnyAuthority("Staf Rekrutmen", "Kepala Bagian", "Pelamar")
                .antMatchers("/lamaran/delete/**").hasAnyAuthority("Kepala Bagian")
                .antMatchers("/api/v1/**").permitAll()
                .antMatchers("/user/add").hasAnyAuthority("Kepala Bagian", "Kepala Departemen HR")
                .antMatchers("/user/user-profile").authenticated()
                .antMatchers("/logout").authenticated()
                .anyRequest().authenticated()
                .and()
                .formLogin()
                .loginPage("/login").permitAll()
                .and()
                .logout().logoutRequestMatcher(new AntPathRequestMatcher("/logout")).logoutSuccessUrl("/login").permitAll()
                .and()
                .cors()
                .and()
                .csrf()
                .disable();
    }
    @Bean
    public BCryptPasswordEncoder encoder(){
        return new BCryptPasswordEncoder();
    }

//   @Autowired
//   public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception{
//       auth.inMemoryAuthentication()
//               .passwordEncoder(encoder())
//               .withUser("odading").password(encoder().encode("mangoleh"))
//               .roles("Kepala Departemen HR");
//   }

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    public void configAuthentication(AuthenticationManagerBuilder auth) throws Exception{
        auth.userDetailsService(userDetailsService).passwordEncoder(encoder());
    }
}
