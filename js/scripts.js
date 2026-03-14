// Show popup window for blood stock
function showBloodStockPopup() {
    $.ajax({
        url: contextPath + '/stock/popup',
        type: 'GET',
        success: function(response) {
            // Create popup overlay
            var popupOverlay = $('<div class="popup-overlay"></div>');
            var popupContent = $('<div class="popup-content"></div>');
            
            // Add close button
            var closeButton = $('<span class="popup-close">&times;</span>');
            closeButton.click(function() {
                popupOverlay.remove();
            });
            
            popupContent.append(closeButton);
            popupContent.append(response);
            popupOverlay.append(popupContent);
            
            // Add to body
            $('body').append(popupOverlay);
            
            // Close popup when clicking outside
            popupOverlay.click(function(e) {
                if ($(e.target).hasClass('popup-overlay')) {
                    popupOverlay.remove();
                }
            });
        },
        error: function() {
            alert('Failed to load blood stock information.');
        }
    });
}

// Document ready function
$(document).ready(function() {
    // Initialize any Bootstrap tooltips
    $('[data-toggle="tooltip"]').tooltip();
    
    // Add any date pickers for filter forms
    if ($.fn.datepicker) {
        $('.datepicker').datepicker({
            format: 'yyyy-mm-dd',
            autoclose: true
        });
    }
    
    // Add event listener for popup button
    $('#showBloodStockBtn').click(function(e) {
        e.preventDefault();
        showBloodStockPopup();
    });
});

// Function to filter tables
function filterTable() {
    var input, filter, table, tr, td, i, txtValue;
    input = document.getElementById("searchInput");
    filter = input.value.toUpperCase();
    table = document.getElementById("dataTable");
    tr = table.getElementsByTagName("tr");
    
    for (i = 0; i < tr.length; i++) {
        if (tr[i].getElementsByTagName("td").length > 0) {
            var found = false;
            var tds = tr[i].getElementsByTagName("td");
            
            for (var j = 0; j < tds.length; j++) {
                td = tds[j];
                if (td) {
                    txtValue = td.textContent || td.innerText;
                    if (txtValue.toUpperCase().indexOf(filter) > -1) {
                        found = true;
                        break;
                    }
                }
            }
            
            if (found) {
                tr[i].style.display = "";
            } else {
                tr[i].style.display = "none";
            }
        }
    }
}

// Confirmation for delete actions
function confirmDelete(message) {
    return confirm(message || "Are you sure you want to delete this item?");
}