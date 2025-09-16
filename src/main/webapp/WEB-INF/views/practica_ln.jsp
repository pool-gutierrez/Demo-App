<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>PRCLanguaje</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<link rel="stylesheet"
	href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.10.4/font/bootstrap-icons.css">
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
	<div class="container-lg mt-5">
		<c:if test="${par!=null}">
			<h1>PRC LANGUAJE</h1>
			<h3>Son un total de ${contadorTotal} palabras</h3>
			<h3>Se mostrarán palabras en el idioma que desea aprender, debe
				ingresar la traducción correcta en su idioma actual</h3>
			<a class="btn btn-primary" href="/prclanguage/practicar-ln">Empezar</a>
			<button type="button" class="btn btn-primary" data-bs-toggle="modal"
				data-bs-target="#modalHistorial">Ver progreso</button>
			<a class="btn btn-primary" href="/prclanguage/">Volver</a>
		</c:if>
		<c:if test="${par==null}">
			<h1>PRC LANGUAJE</h1>
			<h3>Son un total de ${contadorTotal} palabras</h3>
			<h3>Ingresa la traducción correcta de la palabra que se muestra
				a continuación</h3>

			<hr>
			<c:if test="${palabra!=null}">
				<form:form method="post" modelAttribute="palabraEntity"
					action="/prclanguage/continuar-ln">
					<label class="mb-3">(Quedan ${contadorRestante} palabras)</label>
					<div class="row">
						<form:input type="hidden" path="palabraId"
							value="${palabra.palabraId}" />
						<div class="col-6 mb-3">
							<label for="txtLA" class="form-label">${palabra.nombre}</label>
							<form:input type="hidden" path="nombre" value="${palabra.nombre}" />
						</div>
						<div class="col-6 mb-3">
							<form:input type="text" path="traduccion" id="txtLA"
								required="required" cssClass="form-control"
								autofocus="autofocus" autocomplete="off"
								placeholder="Ingrese la traducción de la palabra" />
						</div>
					</div>
					<input type="submit" class="btn btn-primary" value="Continuar">
				</form:form>
			</c:if>
			<c:if test="${palabra==null}">
				<a class="btn btn-primary" href="/prclanguage/nuevo-ln">Intentar
					de nuevo</a>
				<a class="btn btn-primary" href="/prclanguage/reinicio">Reiniciar
					todo</a>
				<button type="button" class="btn btn-primary" data-bs-toggle="modal"
					data-bs-target="#modalHistorial">Ver progreso</button>
				<a class="btn btn-primary" href="/prclanguage/">Volver</a>



				<hr>

				<h3>Resultados</h3>
				<div class="row">
					<div class="col-3 mb-3">
						<label class="form-label">Total de palabras</label> <input
							type="text" class="form-control" readonly="readonly"
							value="${contadorTotal}" />
					</div>
					<div class="col-3 mb-3">
						<label class="form-label">Palabras correctas</label> <input
							type="text" class="form-control" readonly="readonly"
							value="${contadorCorrectos}" />
					</div>
					<div class="col-3 mb-3">
						<label class="form-label">Palabras incorrectas</label> <input
							type="text" class="form-control" readonly="readonly"
							value="${contadorIncorrectos}" />
					</div>
					<div class="col-3 mb-3">
						<label class="form-label">Avance</label> <input type="text"
							class="form-control" readonly="readonly" value="${porcentaje}%" />
					</div>
				</div>
			</c:if>

			<hr>

			<table
				class="table table-striped table-hover text-center align-middle table-borderless">
				<thead class="table-dark">
					<tr>
						<th scope="col">#</th>
						<th scope="col">Palabra</th>
						<th scope="col">Traducción</th>
						<th scope="col">Estado</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="validacion" items="${listaValidaciones}">
						<tr>
							<th>${listaValidaciones.indexOf(validacion)+1}</th>
							<td>${validacion.palabra.nombre}</td>
							<td>${validacion.traduccion}<c:if
									test="${validacion.estado==false}">
									<label class="fw-bold">->
										(${validacion.palabra.traduccion})</label>
								</c:if>
							</td>
							<c:if test="${validacion.estado==true}">
								<td><button class="btn btn-success">
										<i class="bi bi-check-circle"></i>
									</button></td>
							</c:if>
							<c:if test="${validacion.estado==false}">
								<td><button class="btn btn-danger">
										<i class="bi bi-x-circle"></i>
									</button></td>
							</c:if>
						</tr>
					</c:forEach>
				</tbody>
			</table>
		</c:if>

		<div class="modal fade" id="modalHistorial" tabindex="-1"
			aria-labelledby="exampleModalLabel" aria-hidden="true">
			<div class="modal-dialog modal-dialog-centered modal-lg">
				<div class="modal-content">
					<div class="modal-header">
						<h1 class="modal-title fs-5" id="exampleModalLabel">Historial
							de progreso</h1>
						<button type="button" class="btn-close" data-bs-dismiss="modal"
							aria-label="Close"></button>
					</div>
					<div class="modal-body">
						<table class="table text-center">
							<thead>
								<tr>
									<th scope="col">Intento</th>
									<th scope="col">Tiempo</th>
									<th scope="col">Total palabras</th>
									<th scope="col">Respuestas correctas</th>
									<th scope="col">Respuestas incorrectas</th>
									<th scope="col">Progreso</th>
								</tr>
							</thead>
							<tbody>
								<c:forEach var="item" items="${historial}">
									<tr>
										<th scope="row">${historial.indexOf(item)+1}</th>
										<td>${item.tiempo}</td>
										<td>${item.respuestasCorrectas+item.respuestasIncorrectas}</td>
										<td>${item.respuestasCorrectas}</td>
										<td>${item.respuestasIncorrectas}</td>
										<td>${item.porcentaje}%</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</div>
			</div>
		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>