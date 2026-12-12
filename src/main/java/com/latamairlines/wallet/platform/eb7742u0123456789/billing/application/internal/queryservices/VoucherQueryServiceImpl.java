package com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.internal.queryservices;

import com.latamairlines.wallet.platform.eb7742u0123456789.billing.application.queryservices.VoucherQueryService;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.aggregates.Voucher;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.queries.GetAllVouchersQuery;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.model.queries.GetVoucherByIdQuery;
import com.latamairlines.wallet.platform.eb7742u0123456789.billing.domain.repositories.VoucherRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Application service that resolves voucher read queries.
 *
 * @author Gustavo Alonso Olivares Lao
 */
@Service
public class VoucherQueryServiceImpl implements VoucherQueryService {
    private final VoucherRepository voucherRepository;

    public VoucherQueryServiceImpl(VoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @Override
    public List<Voucher> handle(GetAllVouchersQuery query) {
        return voucherRepository.findAll();
    }

    @Override
    public Optional<Voucher> handle(GetVoucherByIdQuery query) {
        return voucherRepository.findById(query.voucherId());
    }
}
