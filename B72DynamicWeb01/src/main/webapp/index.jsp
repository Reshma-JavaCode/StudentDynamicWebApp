<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<title>Registration Form</title>

<!-- Bootstrap 5 CSS -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>

<body>

	<%@ include file="navbar.jsp" %>

	<!-- ================= MAIN CONTENT ================= -->

	<div class="container-fluid mt-5">

		<div class="row">

			<!-- LEFT 3 COLUMNS - EMPTY -->
			<div class="col-md-3"></div>


			<!-- MIDDLE 6 COLUMNS -->
			<div class="col-md-6">

				<div class="card shadow">

					<div class="card-body">

						<h3 class="text-center mb-4">Registration Form</h3>

						<form name="Registration" action="StudentController" method="post">

							<!-- Username -->
							<div class="mb-3">
								<label for="username" class="form-label"> Username </label>
								 <input	type="text" class="form-control" id="username"
									name="username" placeholder="Enter username" required>
							</div>


							<!-- First Name -->
							<div class="mb-3">
								<label for="fname" class="form-label"> First Name </label>
								 <input name="firstname"
									type="text" class="form-control" id="fname"
									placeholder="Enter first name">
							</div>


							<!-- Last Name -->
							<div class="mb-3">
								<label for="lname" class="form-label"> Last Name </label> <input
								name="lastname" type="text" class="form-control" id="lname"
									placeholder="Enter last name">
							</div>


							<!-- Password -->
							<div class="mb-3">
								<label for="password" class="form-label"> Password </label> <input
									name="password" type="password" class="form-control" id="password"
									placeholder="Enter password" required>
							</div>


							<!-- Confirm Password -->
							<div class="mb-3">
								<label for="confirmPassword" class="form-label"> Confirm
									Password </label>
									 <input name="confirmpassword" type="password" class="form-control"
									id="confirmPassword" placeholder="Confirm password" required>
							</div>


							<!-- Submit Button -->
							<div class="d-grid">
								<button type="submit" class="btn btn-primary">Register
								</button>
							</div>


							<!-- Already Registered -->
							<div class="text-center mt-3">

								Already registered? <a href="./login.jsp"> Login here </a>

							</div>

						</form>

					</div>

				</div>

			</div>


			<!-- RIGHT 3 COLUMNS - EMPTY -->
			<div class="col-md-3"></div>

		</div>

	</div>


	<%@ include file="footer.jsp" %>


	<!-- Bootstrap 5 JavaScript -->
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js">
    </script>

</body>
</html>