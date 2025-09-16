<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
	<title>PRCLanguage</title>
	<link
		href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css"
		rel="stylesheet">
	<link rel="stylesheet"
		href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.4/font/bootstrap-icons.css">
</head>
<body>
	<div class="container-lg mt-5">
		<h1>PRC LANGUAGE</h1>
		<h3>Practicar idioma nuevos ingresandos y palabras y su
			signifcado</h3>
			
		<hr>

		<form:form method="post" modelAttribute="palabraEntity"
			action="/prclanguage/registrar">
			<div class="row">
				<div class="col-6 mb-3">
					<label for="txtLA" class="form-label">Texto en el idioma
						nuevo</label>
					<form:input type="text" path="nombre" id="txtLN" required="required"
						cssClass="form-control" autocomplete="off" autofocus="autofocus" 
						placeholder="Ingrese una palabra del idioma que desee aprender"/>
				</div>
				<div class="col-6 mb-3">
					<label for="txtLO" class="form-label">Texto en el idioma
						suyo</label>
					<form:input type="text" path="traduccion" id="txtLA" required="required"
						cssClass="form-control" autocomplete="off"
						placeholder="Ingrese la traducción de la palabra ingresada" />
				</div>
			</div>
			<input type="submit" class="btn btn-primary" value="Registrar">
		</form:form>

		<hr>

		<table
			class="table table-striped table-hover text-center align-middle table-borderless">
			<thead class="table-dark">
				<tr>
					<th scope="col">#</th>
					<th scope="col">Palabra</th>
					<th scope="col">Traducción</th>
					<th scope="col">Acciones</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="palabra" items="${listaPalabras}">
					<tr>
						<th>${listaPalabras.indexOf(palabra)+1}</th>
						<td>${palabra.nombre}</td>
						<td>${palabra.traduccion}</td>
						<td>
							<button type="button" class="btn btn-warning"
								data-bs-toggle="modal" data-bs-target="#editModal${palabra.palabraId}">
								<i class="bi bi-pencil"></i>
							</button>

							<div class="modal fade" id="editModal${palabra.palabraId}" tabindex="-1"
								aria-labelledby="editModal" aria-hidden="true">
								<div class="modal-dialog modal-dialog-centered modal-lg">
									<div class="modal-content">
										<div class="modal-header">
											<h1 class="modal-title fs-5" id="exampleModalLabel">Editar</h1>
											<button type="button" class="btn-close"
												data-bs-dismiss="modal" aria-label="Close"></button>
										</div>
										<form:form method="post" modelAttribute="palabraEntity"
											action="/prclanguage/editar">
											<div class="modal-body text-start">
												<div class="row">
													<form:input type="hidden" path="palabraId" value="${palabra.palabraId}" />
													<div class="col-6 mb-3">
														<label for="txtLA" class="form-label">Texto en el
															idioma nuevo</label>
														<form:input type="text" path="nombre" id="txtLN" required="required"
															cssClass="form-control" value="${palabra.nombre}" autocomplete="off"
															placeholder="Ingrese una palabra del idioma que desee aprender" />
													</div>
													<div class="col-6 mb-3">
														<label for="txtLO" class="form-label">Texto en el
															idioma suyo</label>
														<form:input type="text" path="traduccion" id="txtLA" required="required"
															cssClass="form-control" value="${palabra.traduccion}" autocomplete="off"
															placeholder="Ingrese la traducción de la palabra ingresada" />
													</div>
												</div>
											</div>
											<div class="modal-footer">
												<input type="submit" class="btn btn-primary" value="Editar">
											</div>
										</form:form>
									</div>
								</div>
							</div>
							
							<a class="btn btn-danger" href="/prclanguage/eliminar/${palabra.palabraId}"><i
								class="bi bi-trash3"></i></a>
						</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
		
		<hr>
		
		<div class="text-end">
			<label>Practicar</label>
			<a class="btn btn-success" href="/prclanguage/empezar-ln">Idioma a aprender</a>
			<a class="btn btn-success" href="/prclanguage/empezar-la">Idioma actual</a>
			<a class="btn btn-primary" href="/prclanguage/reinicio">Borrar todo</a>
		</div>
	</div>



	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>