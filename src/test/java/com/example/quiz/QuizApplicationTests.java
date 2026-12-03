package com.example.quiz;

import com.example.quiz.mapper.QuestionMapper;
import com.example.quiz.mapper.UserMapper;
import com.example.quiz.model.quesrion.Question;
import com.example.quiz.model.User.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

@SpringBootTest
class QuizApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private QuestionMapper questionMapper;

    @Test
    public void testSaveUser(){
        User user = new User();
        user.setUserName("toms");
        user.setUserPassword("password123");
        user.setUserRole(0);
        user.setIsDelete(0);

        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);

        // 执行插入，result 是受影响行数，成功为 1
        int result = userMapper.saveUser(user);
        System.out.println(result);

        // @Options 生效：数据库自增id自动回填到user对象
        System.out.println(user.getId());
    }
    @Test
    public void testExistsByName(){
        String name = "toms";
        int result = userMapper.existsByName(name);
        System.out.println(result);
    }

    @Test
    public void testDeleteUserById(){
        Long id = 1L;
        int result = userMapper.deleteUserById(id);
        System.out.println(result);
    }

    @Test
    public void testDeleteUserByUsername(){
        String username = "toms";
        int result = userMapper.deleteByUsername(username);
        System.out.println(result);
    }

    @Test
    public void testInsertQuestion(){
        Question question = new Question();
        question.setQuestionText("What is the capital of France2?");

        question.setAnswer1Text("Paris");
        question.setAnswer1Correct(true);

        question.setAnswer2Text("London");
        question.setAnswer2Correct(false);

        question.setAnswer3Text("Berlin");
        question.setAnswer3Correct(false);

        question.setAnswer4Text("Madrid");
        question.setAnswer4Correct(false);

        question.setIsDelete(0);
        question.setCreateTime(new Date());
        question.setUpdateTime(new Date());

        // 执行插入操作
        int result = questionMapper.insertQuestion(question);
        System.out.println(result);
        System.out.println(question.getId());
    }

    @Test
    public void testDeleteQuestionById(){
        Integer id = 2;
        int result = questionMapper.delQuestionById(id);
        System.out.println(result);
    }

    @Test
    public void testQuestionList(){
        List<Question> qlist = questionMapper.getQuestions();
        for (Question q : qlist) {
            System.out.println(q);
        }
    }


}
