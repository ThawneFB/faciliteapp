$(document).ready(function() {

    // --- 1. LÓGICA PARA ATIVAR O SELECT2 (MENUS COM BUSCA) ---
    // Aplica a biblioteca Select2 nos nossos campos de seleção
    $('#bancoOrigem').select2({
        placeholder: "Digite ou selecione o banco...",
        allowClear: true
    });

    $('#especieBeneficio').select2({
        placeholder: "Digite ou selecione o benefício...",
        allowClear: true
    });


    // --- 2. LÓGICA PARA CAMPOS DINÂMICOS ---
    const selectEspecie = $('#especieBeneficio');
    const groupDcb = $('#group-dcb');
    const inputDcb = $('#dataConcessao');

    function verificarNecessidadeDcb() {
        if (!selectEspecie.length || !groupDcb.length || !inputDcb.length) return;

        const especieSelecionada = selectEspecie.val();
        // Lista de benefícios que exigem a data (Invalidez)
        const especiesQueExigemDCB = ['32', '92'];

        if (especiesQueExigemDCB.includes(especieSelecionada)) {
            groupDcb.removeClass('hidden'); // Mostra o campo
            inputDcb.prop('required', true); // Torna obrigatório
        } else {
            groupDcb.addClass('hidden'); // Esconde o campo
            inputDcb.prop('required', false); // Deixa de ser obrigatório
        }
    }

    // Roda a função quando o usuário muda o benefício
    selectEspecie.on('change', verificarNecessidadeDcb);
    // Roda a função assim que a página carrega, para o caso de um recarregamento
    verificarNecessidadeDcb();


    // --- 3. LÓGICA PARA MÁSCARAS DE DIGITAÇÃO (IMask.js) ---
    const cpfInput = document.getElementById('cpf');
    if (cpfInput) {
        IMask(cpfInput, { mask: '000.000.000-00' });
    }

    const moneyInputs = document.querySelectorAll('.money-mask');
    moneyInputs.forEach(function (input) {
        IMask(input, {
            mask: 'R$ num',
            blocks: {
                num: {
                    mask: Number,
                    scale: 2,
                    thousandsSeparator: '.',
                    padFractionalZeros: true,
                    radix: ','
                }
            }
        });
    });

    const taxaInput = document.getElementById('taxaJurosOriginal');
    if(taxaInput) {
        IMask(taxaInput, {
            mask: 'num %',
            blocks: {
                num: {
                    mask: Number,
                    scale: 2,
                    radix: ',',
                    mapToRadix: ['.']
                }
            },
            prepare: str => str.replace('.', ',')
        });
    }
});