<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire de Demande</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        
        body {
            font-family: Arial, sans-serif;
            background-color: #f5f5f5;
            padding: 20px;
        }
        
        .container {
            max-width: 600px;
            margin: 0 auto;
            background-color: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.1);
        }
        
        h1 {
            color: #333;
            margin-bottom: 30px;
            text-align: center;
        }
        
        .form-group {
            margin-bottom: 20px;
        }
        
        label {
            display: block;
            margin-bottom: 8px;
            color: #555;
            font-weight: bold;
        }
        
        input[type="text"],
        input[type="date"],
        select,
        textarea {
            width: 100%;
            padding: 12px;
            border: 1px solid #ddd;
            border-radius: 4px;
            font-size: 14px;
            transition: border-color 0.3s;
        }
        
        input[type="text"]:focus,
        input[type="date"]:focus,
        select:focus,
        textarea:focus {
            outline: none;
            border-color: #4CAF50;
            box-shadow: 0 0 5px rgba(76, 175, 80, 0.3);
        }
        input[type="text"],
input[type="datetime-local"],   /* ✅ ajoute ça */
select,
textarea {
    width: 100%;
    padding: 12px;
    border: 1px solid #ddd;
    border-radius: 4px;
    font-size: 14px;
    transition: border-color 0.3s;
}

input[type="text"]:focus,
input[type="datetime-local"]:focus,   /* ✅ ajoute ça */
select:focus,
textarea:focus {
    outline: none;
    border-color: #4CAF50;
    box-shadow: 0 0 5px rgba(76, 175, 80, 0.3);
}
        textarea {
            resize: vertical;
            min-height: 100px;
        }
        
        .form-row {
            display: grid;
            grid-template-columns: 1fr 1fr;
            gap: 15px;
        }
        
        .button-group {
            display: flex;
            gap: 10px;
            justify-content: center;
            margin-top: 30px;
        }
        
        button {
            padding: 12px 30px;
            font-size: 16px;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s;
        }
        
        .btn-submit {
            background-color: #4CAF50;
            color: white;
        }
        
        .btn-submit:hover {
            background-color: #45a049;
        }
        
        .btn-reset {
            background-color: #f44336;
            color: white;
        }
        
        .btn-reset:hover {
            background-color: #da190b;
        }
        
        .required {
            color: red;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Formulaire de Demande</h1>
        
        <form action="${pageContext.request.contextPath}/demandes/create" method="POST">
            
            <div class="form-group">
                <label for="reference">Référence <span class="required">*</span></label>
                <input type="text" id="reference" name="reference" required placeholder="Ex: REF-2026-001">
            </div>
            
            <div class="form-row">
                <div class="form-group">
                    <label for="lieu">Lieu <span class="required">*</span></label>
                    <input type="text" id="lieu" name="lieu" required placeholder="Entrez le lieu">
                </div>
                
                <div class="form-group">
                    <label for="dateCreation">Date de création</label>
                  
                    <input type="datetime-local" id="dateCreation" name="dateCreation">
                </div>
            </div>
            
            <div class="form-group">
                <label for="nomClient">Nom du Client <span class="required">*</span></label>
                <input type="text" id="nomClient" name="nomClient" required placeholder="Entrez le nom du client">
            </div>

            <div class="form-group">
                <label for="adresse">Adresse du Client <span class="required">*</span></label>
                <input type="text" id="adresse" name="adresse" required placeholder="Entrez l'adresse du client">
            </div>

            <div class="form-group">
                <label for="commune">Commune <span class="required">*</span></label>
                <select id="commune" name="communeId" required>
                    <option value="">-- Sélectionnez une commune --</option>
                    <c:forEach var="commune" items="${communes}">
                        <option value="${commune.idCommune}">${commune.libelle}</option>
                    </c:forEach>
                </select>
            </div>
            
            <div class="button-group">
                <button type="submit" class="btn-submit">Soumettre</button>
                <button type="reset" class="btn-reset">Réinitialiser</button>
            </div>
            
        </form>
    </div>
</body>
</html>
