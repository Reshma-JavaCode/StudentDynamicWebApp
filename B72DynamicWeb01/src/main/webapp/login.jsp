<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Registration Form</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body>

<%@ include file="navbar.jsp" %>


    <!-- ================= MAIN CONTENT ================= -->

    <div class="container-fluid mt-5">

        <div class="row">

            <!-- LEFT 3 COLUMNS - EMPTY -->
            <div class="col-md-3">
            </div>


            <!-- MIDDLE 6 COLUMNS -->
            <div class="col-md-6">

                <div class="card shadow">

                    <div class="card-body">

                        <h3 class="text-center mb-4">
                            Login Form
                        </h3>

                        <form name="Login" action="./LoginController" method="post">

                            <!-- Username -->
                            <div class="mb-3">
                                <label for="username" class="form-label">
                                    Username
                                </label>

                                <input type="text" name="username"
                                       class="form-control"
                                       id="username"
                                       placeholder="Enter username">
                            </div>


                            
                            <!-- Password -->
                            <div class="mb-3">
                                <label for="password" class="form-label">
                                    Password
                                </label>

                                <input type="password" name="password"
                                       class="form-control"
                                       id="password"
                                       placeholder="Enter password">
                            </div>


                 


                            <!-- Submit Button -->
                            <div class="d-grid">
                                <button type="submit"
                                        class="btn btn-primary">
                                    Login
                                </button>
                            </div>


                            <!-- Already Registered -->
                            <div class="text-center mt-3">

                                New User??

                                <a href="./index.jsp">
                                    Register here
                                </a>

                            </div>

                        </form>

                    </div>

                </div>

            </div>


            <!-- RIGHT 3 COLUMNS - EMPTY -->
            <div class="col-md-3">
            </div>

        </div>

    </div>


    <!-- ================= FOOTER ================= -->

   <%@ include file="footer.jsp" %>


    <!-- Bootstrap 5 JavaScript -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>

</body>
</html>