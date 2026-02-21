
<%@ taglib prefix="c" uri="jakarta.tags.core" %>



<table border="2">
  <tr>
    <th>TRAINNO</th>
    <th>TRAINNAME</th>
    <th>SOURCE</th>
    <th>DESTINATION</th>
    <th>DEPART TIME</th>
    <th>ARRIV TIME</th>
    </tr>
    

<c:if test="${!empty trains}">
  <c:forEach items="${trains}" var="train">
      <tr>
        <td>  <c:out value="${train.trainNo}"/>  </td>
        <td>  <c:out value="${train.trainName}"/>  </td>
        <td>  <c:out value="${train.source}"/>  </td>
        <td>  <c:out value="${train.destination}"/>  </td>
        <td>  <c:out value="${train.departureTime}"/>  </td>
        <td>  <c:out value="${train.arrivalTime}"/>  </td>
      </tr>
      
  </c:forEach>  
</c:if>
</table>