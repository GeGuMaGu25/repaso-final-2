package com.latamairlines.wallet.platform.eb7742u0123456789.redemption.application.commandservices;

import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.aggregates.Redemption;
import com.latamairlines.wallet.platform.eb7742u0123456789.redemption.domain.model.commands.CreateRedemptionCommand;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.ApplicationError;
import com.latamairlines.wallet.platform.eb7742u0123456789.shared.application.result.Result;

/**
 * Application service contract for commands over the {@link Redemption} aggregate.
 *
 * @author Gustavo Alonso Olivares Lao
 */
public interface RedemptionCommandService {
    /**
     * Handles redemption creation.
     *
     * @param command command containing initial redemption data
     * @return created redemption identifier or an application error
     * @see CreateRedemptionCommand
     */
    Result<Long, ApplicationError> handle(CreateRedemptionCommand command);
}
