package ru.eclipsenetworks.config;

import ru.eclipsenetworks.model.*;
import ru.eclipsenetworks.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {
 @Bean CommandLineRunner seed(EmployeeRepository employees, ScenarioRepository scenarios, PasswordEncoder encoder){
  return args -> {
   if(employees.findByEmployeeCode("ECLIPSE-001").isEmpty()){
    Employee e=new Employee(); e.setEmployeeCode("ECLIPSE-001"); e.setDisplayName("Демонстрационный сотрудник"); e.setRole("ADMIN"); e.setPassword(encoder.encode("ChangeMe123!")); employees.save(e);
   }
   add(scenarios,"Фишинговое письмо","Социальная инженерия","Письмо якобы от корпоративного сервиса просит срочно подтвердить пароль по неизвестной ссылке.","Как следует поступить?","Перейти по ссылке и ввести пароль","Проверить отправителя и сообщить в ИБ","Переслать письмо коллегам","B","Не переходите по подозрительным ссылкам. Проверьте отправителя по независимому каналу и сообщите о письме ответственным за ИБ.");
   add(scenarios,"Подозрительное вложение","Вредоносное ПО","В неожиданном письме пришёл архив с документом, который требует включить макросы.","Какое действие безопаснее?","Включить макросы","Открыть файл на рабочем компьютере","Не запускать вложение и передать письмо на проверку","C","Не запускайте неизвестные вложения и макросы. Передайте сообщение специалистам ИБ.");
   add(scenarios,"Повторное использование пароля","Защита учётных записей","Сотрудник использует один пароль для корпоративной почты и нескольких внешних сайтов.","Как снизить риск компрометации?","Использовать уникальные сложные пароли и менеджер паролей","Отправить пароль коллеге для хранения","Записать пароль на стикере","A","Для каждого сервиса используйте уникальный пароль, храните его в надёжном менеджере и включайте многофакторную аутентификацию.");
   add(scenarios,"Неожиданный запрос данных","Социальная инженерия","Человек по телефону представляется сотрудником поддержки и просит сообщить код подтверждения.","Что нужно сделать?","Сообщить код, если собеседник знает имя","Отказать и проверить запрос через официальный канал","Отправить код в рабочий чат","B","Коды подтверждения и пароли нельзя сообщать другим лицам. Проверяйте обращения через известные официальные контакты.");
   add(scenarios,"Потеря рабочего устройства","Защита данных","Сотрудник обнаружил, что рабочий ноутбук с доступом к корпоративной почте потерян.","Какое действие первоочередное?","Ничего не делать до следующего дня","Сообщить ответственным и инициировать блокировку доступа","Опубликовать объявление с рабочей почтой","B","Нужно незамедлительно сообщить об инциденте, чтобы заблокировать сессии и учётные данные, а также выполнить внутренний регламент.");
  };
 }
 private void add(ScenarioRepository repo,String title,String cat,String desc,String q,String a,String b,String c,String correct,String exp){
  if(repo.existsByTitle(title)) return; Scenario s=new Scenario(); s.setTitle(title);s.setCategory(cat);s.setDescription(desc);s.setQuestionText(q);s.setOptionA(a);s.setOptionB(b);s.setOptionC(c);s.setCorrectOption(correct);s.setExplanation(exp);repo.save(s);
 }
}
