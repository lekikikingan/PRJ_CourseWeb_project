package controller;

/**
 * This class is responsible for handling course enrollment requests. It will process the enrollment logic, such as validating user input, checking course availability, and updating the database accordingly. The controller will also manage the response to the client, providing feedback on the success or failure of the enrollment process.
 * To enroll, we need 2 parameters: courseID and userID.
 * The controller will check if the user is logged in, if the course exists,
 * and if the user is eligible to enroll in the course. If all checks pass, the controller will add an enrollment record to the database and return a success message.
 * If any check fails, it will return an appropriate error message.
 */
public class EnrollController {
}
