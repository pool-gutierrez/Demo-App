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

<link rel="stylesheet"
	href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>
	<div class="container mt-5">
		<div class="row justify-content-center">
			<div class="col-md-12">
				<c:if test="${par!=null}">
					<h1 class="text-center mb-4">PRC LANGUAJE</h1>

					<div class="counter-section mb-4">
						<p>
							<strong>Son un total de <span id="wordCounter">${contadorTotal}</span>
								palabras
							</strong>
						</p>
					</div>

					<div class="instructions mb-4">
						<h5>Instrucciones:</h5>
						<p>Se le mostrarán palabras en su idioma actual, debe ingresar
							la traducción correcta en el idioma que desea aprender.</p>
					</div>

					<div class="d-grid gap-3">
						<button class="btn btn-info" data-bs-toggle="modal"
							data-bs-target="#modalHistorial">Ver Progreso</button>
						<a class="btn btn-success" href="/prclanguage/practicar-la">Empezar</a>
						<a class="btn btn-warning" href="/prclanguage/">Volver</a>
					</div>
				</c:if>


				<c:if test="${par==null}">
					<h1 class="text-center mb-4">PRC LANGUAJE</h1>

					<div class="instructions mb-4">
						<h5>Instrucciones:</h5>
						<p>Ingresa la traducción correcta de la palabra que se muestra
							a continuación.</p>
					</div>

					<hr>

					<c:if test="${palabra!=null}">
						<form:form method="post" modelAttribute="palabraEntity"
							action="/prclanguage/continuar-la">

							<div class="row mb-4 justify-content-center">
								<div class="col-8">
									<div class="alert alert-info text-center fs-4">
										<strong>Quedan ${contadorRestante} palabras</strong>
									</div>
								</div>
							</div>

							<div class="row mb-4 justify-content-center">
								<div class="col-3">
									<form:input type="hidden" path="palabraId"
										value="${palabra.palabraId}" />
									<div class="fs-2 me-4">
										<span class="text-primary">${palabra.traduccion}</span>
									</div>
								</div>
								<div class="col-5">
									<form:input type="hidden" path="traduccion"
										value="${palabra.traduccion}" />
									<div>
										<form:input type="text" path="nombre" id="txtLN"
											required="required" cssClass="form-control"
											autofocus="autofocus" autocomplete="off"
											placeholder="Ingrese la traducción de la palabra" />
									</div>
								</div>
							</div>
							<div class="row mb-4 justify-content-center">
								<div class="col-md-6 text-center">
									<input type="submit" class="btn btn-primary btn-lg"
										value="Validar">
								</div>
							</div>
						</form:form>
					</c:if>

					<c:if test="${palabra==null}">
						<h3 class="text-center">Resultados</h3>

						<div class="row mb-4">
							<div class="col-md-3">
								<div
									class="card text-center shadow-sm d-flex align-items-stretch">
									<div class="card-body">
										<h5 class="card-title text-primary">Total</h5>
										<p class="card-text fs-4">${contadorTotal}</p>
									</div>
								</div>
							</div>

							<div class="col-md-3">
								<div
									class="card text-center shadow-sm d-flex align-items-stretch">
									<div class="card-body">
										<h5 class="card-title text-success">Correctas</h5>
										<p class="card-text fs-4">${contadorCorrectos}</p>
									</div>
								</div>
							</div>

							<div class="col-md-3">
								<div
									class="card text-center shadow-sm d-flex align-items-stretch">
									<div class="card-body">
										<h5 class="card-title text-danger">Incorrectas</h5>
										<p class="card-text fs-4">${contadorIncorrectos}</p>
									</div>
								</div>
							</div>

							<div class="col-md-3">
								<div
									class="card text-center shadow-sm d-flex align-items-stretch">
									<div class="card-body">
										<h5 class="card-title text-info">Progreso</h5>
										<div class="progress" style="height: 36px;">
											<div class="progress-bar bg-info" role="progressbar"
												style="width: ${porcentaje}%" aria-valuenow="${porcentaje}"
												aria-valuemin="0" aria-valuemax="100">
												<span class="fs-4 text-white">${porcentaje}%</span>
											</div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</c:if>

					<hr>

					<table
						class="table table-striped table-hover text-center align-middle table-borderless mb-4 mt-4">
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
									<td>${validacion.palabra.traduccion}</td>
									<td>${validacion.traduccion}<c:if
											test="${validacion.estado==false}">
											<label class="fw-bold">=> </label>
											<label class="text-success fw-bold">
												${validacion.palabra.nombre}</label>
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
					
					<hr>

					<c:if test="${palabra==null}">
						<div class="d-grid gap-3 mt-4">
							<button class="btn btn-info" data-bs-toggle="modal"
								data-bs-target="#modalHistorial">Ver Progreso</button>
							<a class="btn btn-primary" href="/prclanguage/nuevo-la">Intentar de nuevo</a>
							<a class="btn btn-secondary" href="/prclanguage/reinicio">Reiniciar todo</a>
							<a class="btn btn-warning" href="/prclanguage/">Volver</a>
						</div>
					</c:if>
				</c:if>

			</div>
		</div>
	</div>

	<div class="modal fade" id="modalHistorial" tabindex="-1"
		aria-labelledby="modalHistorialLabel" aria-hidden="true">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="progressModalLabel">Historial de
						intentos</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">

					<ul class="list-group">
						<c:forEach var="item" items="${historial}">
							<li class="list-group-item mb-3"><strong>Intento
									${historial.indexOf(item)+1}</strong><br>
								<div class="d-flex justify-content-between">
									<div>Tiempo: ${item.tiempo}</div>
									<div>Total palabras:
										${item.respuestasCorrectas+item.respuestasIncorrectas}</div>
									<div>Respuestas correctas: ${item.respuestasCorrectas}</div>
									<div>Respuestas incorrectas:
										${item.respuestasIncorrectas}</div>
								</div> Progreso:
								<div class="progress">
									<div class="progress-bar" role="progressbar"
										style="width: ${item.porcentaje}%"
										aria-valuenow="${item.porcentaje}" aria-valuemin="0"
										aria-valuemax="100">${item.porcentaje}%</div>
								</div></li>
						</c:forEach>
					</ul>
				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">Cerrar</button>
				</div>
			</div>
		</div>
	</div>


	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>