// Billing page: live calculation + add/remove product rows

function money(n) {
    return n.toFixed(2);
}

function recalc() {
    var subtotal = 0;
    var rows = document.querySelectorAll('#items tbody tr');

    rows.forEach(function (row) {
        var select = row.querySelector('select');
        var qtyInput = row.querySelector('.qty');
        var option = select.options[select.selectedIndex];

        var price = parseFloat(option.dataset.price) || 0;
        var stock = option.dataset.stock || '';
        var qty = parseInt(qtyInput.value) || 0;
        var line = price * qty;

        qtyInput.max = stock;                       // stock se zyada quantity browser hi rok dega
        row.querySelector('.price').textContent = money(price);
        row.querySelector('.line').textContent = money(line);
        subtotal += line;
    });

    var discountPct = parseFloat(document.getElementById('discount').value) || 0;
    var gstPct = parseFloat(document.getElementById('gst').value) || 0;

    var discount = subtotal * discountPct / 100;
    var taxable = subtotal - discount;
    var gst = taxable * gstPct / 100;
    var total = taxable + gst;

    document.getElementById('sumSubtotal').textContent = money(subtotal);
    document.getElementById('sumDiscount').textContent = money(discount);
    document.getElementById('sumGst').textContent = money(gst);
    document.getElementById('sumTotal').textContent = money(total);
}

function addRow() {
    var tbody = document.querySelector('#items tbody');
    var copy = tbody.rows[0].cloneNode(true);
    copy.querySelector('select').selectedIndex = 0;
    copy.querySelector('.qty').value = 1;
    tbody.appendChild(copy);
    recalc();
}

function removeRow(button) {
    var tbody = document.querySelector('#items tbody');
    if (tbody.rows.length > 1) {
        button.closest('tr').remove();
        recalc();
    }
}

document.addEventListener('input', recalc);
document.addEventListener('change', recalc);
document.addEventListener('DOMContentLoaded', recalc);
