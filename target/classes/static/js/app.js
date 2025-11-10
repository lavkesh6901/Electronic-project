// Main application JavaScript for ElectroRepair
document.addEventListener('DOMContentLoaded', function() {
    initializeApp();
});

function initializeApp() {
    initializeTooltips();
    initializeAutoDismissAlerts();
    initializeFormValidation();
    initializeQuantityControls();
    initializeModalHandlers();
    initializeFilterHandlers();
}

// Initialize Bootstrap tooltips
function initializeTooltips() {
    var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
    var tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
        return new bootstrap.Tooltip(tooltipTriggerEl);
    });
}

// Auto-dismiss alerts after 5 seconds
function initializeAutoDismissAlerts() {
    setTimeout(function() {
        var alerts = document.querySelectorAll('.alert:not(.alert-permanent)');
        alerts.forEach(function(alert) {
            var bsAlert = new bootstrap.Alert(alert);
            bsAlert.close();
        });
    }, 5000);
}

// Enhanced form validation
function initializeFormValidation() {
    const forms = document.querySelectorAll('.needs-validation');
    Array.from(forms).forEach(form => {
        form.addEventListener('submit', event => {
            if (!form.checkValidity()) {
                event.preventDefault();
                event.stopPropagation();

                // Add shake animation to invalid fields
                const invalidFields = form.querySelectorAll(':invalid');
                invalidFields.forEach(field => {
                    field.classList.add('invalid-shake');
                    setTimeout(() => {
                        field.classList.remove('invalid-shake');
                    }, 600);
                });
            }
            form.classList.add('was-validated');
        }, false);
    });
}

// Quantity controls for product pages
function initializeQuantityControls() {
    // Increase quantity
    document.querySelectorAll('.btn-increase').forEach(btn => {
        btn.addEventListener('click', function() {
            const input = document.querySelector(this.dataset.target);
            const max = parseInt(input.getAttribute('max')) || 999;
            const currentValue = parseInt(input.value) || 0;
            if (currentValue < max) {
                input.value = currentValue + 1;
                updateQuantityDependentElements(input);
            }
        });
    });

    // Decrease quantity
    document.querySelectorAll('.btn-decrease').forEach(btn => {
        btn.addEventListener('click', function() {
            const input = document.querySelector(this.dataset.target);
            const min = parseInt(input.getAttribute('min')) || 1;
            const currentValue = parseInt(input.value) || 1;
            if (currentValue > min) {
                input.value = currentValue - 1;
                updateQuantityDependentElements(input);
            }
        });
    });

    // Quantity input change
    document.querySelectorAll('.quantity-input').forEach(input => {
        input.addEventListener('change', function() {
            updateQuantityDependentElements(this);
        });
    });
}

function updateQuantityDependentElements(input) {
    // Update any elements that depend on quantity (like total price)
    const productPrice = input.closest('.product-card')?.querySelector('.product-price');
    if (productPrice) {
        const price = parseFloat(productPrice.dataset.price) || 0;
        const quantity = parseInt(input.value) || 1;
        const totalElement = productPrice.closest('.product-card').querySelector('.product-total');
        if (totalElement) {
            totalElement.textContent = '$' + (price * quantity).toFixed(2);
        }
    }
}

// Modal handlers
function initializeModalHandlers() {
    // Clear form when modal is hidden
    document.querySelectorAll('.modal').forEach(modal => {
        modal.addEventListener('hidden.bs.modal', function () {
            const form = this.querySelector('form');
            if (form && form.classList.contains('needs-validation')) {
                form.classList.remove('was-validated');
                form.reset();
            }
        });
    });
}

// Filter handlers for admin pages
function initializeFilterHandlers() {
    // Status filter for appointments
    const statusFilter = document.getElementById('statusFilter');
    if (statusFilter) {
        statusFilter.addEventListener('change', filterAppointments);
    }
}

function filterAppointments() {
    const statusFilter = document.getElementById('statusFilter').value;
    const rows = document.querySelectorAll('#appointmentsTable tbody tr');
    let visibleCount = 0;

    rows.forEach(row => {
        if (!statusFilter || row.getAttribute('data-status') === statusFilter) {
            row.style.display = '';
            visibleCount++;

            // Add fade-in animation
            row.classList.add('fade-in');
        } else {
            row.style.display = 'none';
            row.classList.remove('fade-in');
        }
    });

    // Show message if no rows visible
    const noResultsElement = document.getElementById('noResultsMessage');
    if (visibleCount === 0) {
        if (!noResultsElement) {
            const message = document.createElement('tr');
            message.id = 'noResultsMessage';
            message.innerHTML = `<td colspan="8" class="text-center py-4 text-muted">
                <i class="fas fa-search fa-2x mb-2"></i><br>
                No appointments match the selected filter.
            </td>`;
            document.querySelector('#appointmentsTable tbody').appendChild(message);
        }
    } else if (noResultsElement) {
        noResultsElement.remove();
    }
}

// Utility functions
function formatCurrency(amount) {
    return new Intl.NumberFormat('en-US', {
        style: 'currency',
        currency: 'USD'
    }).format(amount);
}

function formatDate(dateString) {
    return new Date(dateString).toLocaleDateString('en-US', {
        year: 'numeric',
        month: 'short',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

// API functions (for future enhancements)
const ApiService = {
    async get(url) {
        try {
            const response = await fetch(url);
            return await response.json();
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    },

    async post(url, data) {
        try {
            const response = await fetch(url, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(data)
            });
            return await response.json();
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    }
};

// Export for global access
window.ElectroRepair = {
    initializeApp,
    ApiService,
    formatCurrency,
    formatDate
};